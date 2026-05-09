//  Enum representing the four directions a tank or bullet can face or move.
public enum Direction {
    UP, DOWN, LEFT, RIGHT;
}
//  Enum representing the current state of the game.
enum GameState {
    START, // Initial start state (I didn't use but available)
    RUNNING, // Game is actively running
    PAUSED,  // Game is paused
    STOPPED // Game has ended
}
