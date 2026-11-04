/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the core scoring logic for the tank game.
     * 
     * @param points Points to add to the current score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Update the game score with a default point value.
     * This method is called when a basic game event occurs that affects the score.
     */
    public void updateScore() {
        // Default point increase for a basic game event
        this.updateScore(10);
    }
    
    /**
     * Get the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}