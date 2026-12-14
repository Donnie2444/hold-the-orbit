package holdtheorbit.core;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

import holdtheorbit.gui.ScreenManager;

public class GamePanel extends JPanel implements KeyListener {

    private final int width;
    private final int height;
    private final ScreenManager screens;

    /**
     * The game always thinks in a fixed 1280 x 720 world. The window can be
     * smaller (a small or scaled laptop screen) or bigger (maximised), so the
     * panel scales that world to fit and keeps the picture's shape.
     */
    public GamePanel(int width, int height, ScreenManager screens) {
        this(width, height, width, height, screens);
    }

    public GamePanel(int width, int height, int windowWidth, int windowHeight,
                     ScreenManager screens) {
        this.width = width;
        this.height = height;
        this.screens = screens;
        setPreferredSize(new Dimension(windowWidth, windowHeight));
        setBackground(Color.BLACK);
        setDoubleBuffered(true);
        setFocusable(true);
        addKeyListener(this);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                double scale = scale();
                int gameX = (int) ((e.getX() - offsetX(scale)) / scale);
                int gameY = (int) ((e.getY() - offsetY(scale)) / scale);
                screens.handleClick(gameX, gameY);
            }
        });
    }

    public void updateGame() {
        screens.update();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        AffineTransform original = g2.getTransform();
        double scale = scale();
        g2.translate(offsetX(scale), offsetY(scale));
        g2.scale(scale, scale);
        g2.clipRect(0, 0, width, height);
        screens.render(g2);
        g2.setTransform(original);
        // On Linux (and WSL) drawing commands are buffered; flush them every
        // frame, otherwise the game stutters.
        Toolkit.getDefaultToolkit().sync();
    }

    private double scale() {
        double sx = getWidth() / (double) width;
        double sy = getHeight() / (double) height;
        double s = Math.min(sx, sy);
        return s > 0 ? s : 1.0;
    }

    private double offsetX(double scale) { return (getWidth() - width * scale) / 2.0; }

    private double offsetY(double scale) { return (getHeight() - height * scale) / 2.0; }

    @Override
    public void keyPressed(KeyEvent e)  { screens.handleKeyPressed(e.getKeyCode()); }

    @Override
    public void keyReleased(KeyEvent e) { screens.handleKeyReleased(e.getKeyCode()); }

    @Override
    public void keyTyped(KeyEvent e)    { }
}