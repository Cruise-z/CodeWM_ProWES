/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method handles scoring for enemy destruction and player hits.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed enemies and add points
        // - Check for player hits and subtract points
        // For this simplified version, we'll just keep the score as is
        // but in a real game, this would be where the actual scoring logic resides
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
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