package holdtheorbit.core;

import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;

import holdtheorbit.audio.SoundManager;
import holdtheorbit.gui.ScreenFactory;
import holdtheorbit.gui.ScreenManager;

public class Game {

    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;
    private static final int TARGET_FPS = 60;

    private final JFrame frame;
    private final GamePanel panel;
    private final GameLoop loop;

    public Game(BufferedImage background) {
        ScreenManager screens = new ScreenManager();
        ScreenFactory factory = new ScreenFactory(WIDTH, HEIGHT, background);
        screens.setScreen(factory.createMenu());

        SoundManager sound = new SoundManager();
        sound.playMusicLoop("resources/sounds/music.wav");
        sound.setVolume(0.7f);

        // Shrink the window if the screen is too small for 1280 x 720 (for
        // example a laptop with 125-150 % scaling, or WSL). Room is left for
        // the title bar so the whole game stays visible.
        Rectangle usable = GraphicsEnvironment.getLocalGraphicsEnvironment()
                                              .getMaximumWindowBounds();
        double fit = Math.min(1.0, Math.min((usable.width - 20) / (double) WIDTH,
                                            (usable.height - 60) / (double) HEIGHT));
        int windowWidth = (int) (WIDTH * fit);
        int windowHeight = (int) (HEIGHT * fit);
        panel = new GamePanel(WIDTH, HEIGHT, windowWidth, windowHeight, screens);
        loop = new GameLoop(panel, TARGET_FPS);

        frame = new JFrame("Hold the Orbit");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    public void start() {
        frame.setVisible(true);
        panel.requestFocusInWindow();
        loop.start();
    }
}