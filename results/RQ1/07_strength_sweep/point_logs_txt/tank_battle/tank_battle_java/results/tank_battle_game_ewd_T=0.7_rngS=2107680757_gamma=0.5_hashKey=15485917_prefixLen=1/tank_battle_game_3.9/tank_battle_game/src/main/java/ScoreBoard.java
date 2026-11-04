/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring system for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     * For example, when a tank is destroyed or a bullet hits a target.
     */
    public void updateScore() {
        // In a more complete implementation, this would contain logic to update
        // the score based on game events like destroying enemies, hitting targets, etc.
        // For this simplified version, we'll just keep the score as is.
        // In a real game, this might increment based on kills or other achievements.
    }

    /**
     * Gets the current score.
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score to a specific value.
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Adds points to the current score.
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}