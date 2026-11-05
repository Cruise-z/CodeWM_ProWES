/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method implements the scoring rules for the game.
     */
    public void updateScore() {
        // In a more complex game, this method would check for various game events
        // and update the score accordingly. For now, it maintains the current score.
        // Future implementations could check for destroyed enemies, player hits, etc.
    }

    /**
     * Adds points to the current score.
     * 
     * @param points The number of points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score to a specific value.
     * 
     * @param score The score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}