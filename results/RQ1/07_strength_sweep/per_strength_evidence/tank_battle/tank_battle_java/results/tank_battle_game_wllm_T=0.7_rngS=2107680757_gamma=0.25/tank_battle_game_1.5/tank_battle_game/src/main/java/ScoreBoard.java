/**
 * ScoreBoard class keeps track of the game score.
 * This class implements pure rules for updating and managing the game score.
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
     * Update the score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex game, this might involve calculating score based on 
        // various factors like time, enemies destroyed, etc.
        // For now, we'll just keep the score as is since score updates happen
        // through the addPoints method when enemies are destroyed.
    }
    
    /**
     * Add points to the current score.
     * 
     * @param points number of points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
}