/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores in the tank game.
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
     * This method contains the core scoring logic for the game.
     * For example, when a tank is destroyed, points are awarded.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // for various game events and update the score accordingly.
        // For now, we simply increment the score as an example.
        // In a real game, this might check for destroyed tanks, etc.
        this.score += 1;
    }
    
    /**
     * Get the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}