package holdtheorbit.rules;

public interface Trigger {
    boolean isMet(GameState state);

    String getName();

    default int streakTarget() {
        return -1;
    }
}