/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_DESTROYED_POINTS = -50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * For now, this method just prints a message indicating the score update.
     * In a more complete implementation, this would handle different scoring scenarios.
     */
    public void updateScore() {
        // In a real implementation, this method would:
        // 1. Check for destroyed enemies and add points
        // 2. Check for player destruction and subtract points
        // 3. Update the internal score accordingly
        
        // For now, we'll just print the current score
        System.out.println("Current Score: " + this.score);
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtracts points from the current score.
     *
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }
}