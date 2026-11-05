/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this method would be called
     * when events occur such as enemy destruction or player hit.
     */
    public void updateScore() {
        // For now, we'll just simulate score changes
        // In a full implementation, this would be triggered by actual game events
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
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}