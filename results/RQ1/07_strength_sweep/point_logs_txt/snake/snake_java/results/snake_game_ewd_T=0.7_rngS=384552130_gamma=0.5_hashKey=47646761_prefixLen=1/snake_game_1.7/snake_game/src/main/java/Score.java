/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    // Current score of the player
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score by incrementing it by one.
     */
    public void update() {
        this.score++;
    }
    
    /**
     * Returns the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}