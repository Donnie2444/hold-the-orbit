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
        // Fixed time step: the game logic always advances in steps of exactly
        // 1/60 s of REAL time. If drawing is slow (e.g. WSL) and a frame took
        // longer, we run the missed steps before drawing again, so aliens and
        // bullets keep the same real speed instead of moving in slow motion.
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
                lag = 0; // far behind (e.g. window dragged): don't race to catch up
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