/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * This method implements the core scoring logic for the tank game.
     */
    public void updateScore() {
        // In a more complex implementation, this method would examine
        // the state of the game and update the score accordingly.
        // For this simplified version, we'll just increment the score
        // as an example of how scoring might work.
        this.score += 10;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the score to a specified value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}