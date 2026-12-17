package holdtheorbit.core;

public class GameLoop implements Runnable {

    private final GamePanel panel;
    private final int targetFps;
    private boolean running;
    private Thread thread;

    public GameLoop(GamePanel panel, int targetFps) {
        this.panel = panel;
        this.targetFps = targetFps;
        this.running = false;
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        thread = new Thread(this, "GameLoop");
        thread.start();
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        final long frameTimeNanos = 1_000_000_000L / targetFps;
        final int maxCatchUpSteps = 5;
        long previous = System.nanoTime();
        long lag = 0;
        while (running) {
            long now = System.nanoTime();
            lag += now - previous;
            previous = now;

            int steps = 0;
            while (lag >= frameTimeNanos && steps < maxCatchUpSteps) {
                panel.updateGame();
                lag -= frameTimeNanos;
                steps++;
            }
            if (steps == maxCatchUpSteps) {
                lag = 0;
            }
            panel.repaint();

            long sleepNanos = frameTimeNanos - (System.nanoTime() - previous) - lag;
            if (sleepNanos > 0) {
                try {
                    Thread.sleep(sleepNanos / 1_000_000L,
                                 (int) (sleepNanos % 1_000_000L));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    running = false;
                }
            }
        }
    }
}