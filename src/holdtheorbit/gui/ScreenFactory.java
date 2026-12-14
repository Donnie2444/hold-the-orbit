package holdtheorbit.gui;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import holdtheorbit.exceptions.AssetLoadException;
import holdtheorbit.rules.RuleEngine;

public class ScreenFactory {

    private final int width;
    private final int height;
    private final BufferedImage background;

    public ScreenFactory(int width, int height, BufferedImage background) {
        this.width = width;
        this.height = height;
        this.background = scaleOnce(background, width, height);
    }

    /**
     * The background file is bigger than the screen. Scaling it every frame is
     * slow on machines without graphics acceleration (e.g. WSL), so we scale it
     * once here and every screen draws the ready-made copy.
     */
    private static BufferedImage scaleOnce(BufferedImage src, int width, int height) {
        if (src == null || (src.getWidth() == width && src.getHeight() == height)) {
            return src;
        }
        BufferedImage scaled = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = scaled.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                           RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(src, 0, 0, width, height, null);
        g.dispose();
        return scaled;
    }

    public MainMenuScreen createMenu() {
        return new MainMenuScreen(width, height, background, this);
    }

    public GameScreen createGame(RuleEngine ruleEngine) throws AssetLoadException {
        return new GameScreen(width, height, background, ruleEngine, this);
    }

    public int getWidth()  { return width; }
    public int getHeight() { return height; }
    public BufferedImage getBackground() { return background; }
}