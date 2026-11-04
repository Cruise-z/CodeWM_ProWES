/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * This method is called during the game loop to update the score
     * based on game events such as destroying enemies.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score
        // based on destroyed enemies, time survived, etc.
        // For now, we'll just increment the score by a fixed amount
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score of the game
     */
    public int getScore() {
        return this.score;
    }
}