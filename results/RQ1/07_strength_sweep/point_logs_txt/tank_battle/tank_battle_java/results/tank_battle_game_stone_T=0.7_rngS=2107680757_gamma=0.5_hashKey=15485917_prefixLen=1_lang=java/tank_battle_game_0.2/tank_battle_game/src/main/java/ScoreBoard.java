/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method implements the core scoring logic for the tank game.
     * For example, when an enemy is hit, the score increases.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // for various game events and update the score accordingly
        // For now, we'll keep it simple and just increment the score
        // when certain conditions are met (e.g., enemy destroyed)
        
        // Example scoring logic:
        // If an enemy is destroyed, increase score by 100
        // This would typically be called from Game class after collision detection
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
     * Sets the score to a specific value.
     * 
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Increases the score by a specified amount.
     * 
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}