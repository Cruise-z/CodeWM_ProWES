/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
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
     * This method contains the logic for updating the score based on game events.
     * For example, when a tank is destroyed, points are awarded.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed tanks
        // - Award points accordingly
        // - Update the score variable
        
        // For now, we'll just increment the score by a fixed amount
        // to demonstrate the concept
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}