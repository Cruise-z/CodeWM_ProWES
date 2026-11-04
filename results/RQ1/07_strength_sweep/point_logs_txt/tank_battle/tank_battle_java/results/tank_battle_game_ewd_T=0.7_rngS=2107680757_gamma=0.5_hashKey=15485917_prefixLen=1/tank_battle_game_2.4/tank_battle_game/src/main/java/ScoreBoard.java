/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * Currently increments score when an enemy is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this would contain more sophisticated scoring logic
        // For now, we'll just increment score for each enemy hit
        
        // This is a placeholder for future scoring logic
        // The actual scoring would depend on the game rules implemented elsewhere
        // For example, hitting an enemy might increase score by 100 points
        // But since we don't have a specific scoring system yet, we'll leave this empty
        // In a real implementation, this method would:
        // 1. Check for destroyed enemies
        // 2. Add points to the score for each destruction
        // 3. Potentially handle other scoring events like special items, time bonuses, etc.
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
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}