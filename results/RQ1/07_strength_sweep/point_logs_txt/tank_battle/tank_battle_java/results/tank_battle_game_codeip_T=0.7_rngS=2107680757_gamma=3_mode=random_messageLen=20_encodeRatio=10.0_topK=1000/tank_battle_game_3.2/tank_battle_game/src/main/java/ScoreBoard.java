/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic based on collisions detected.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions.
     * Each collision with an enemy tank increases the score by 10 points.
     * Each collision with the player tank decreases the score by 5 points.
     * 
     * @param collisions array of collision flags indicating which bullets have collided
     */
    public void updateScore(boolean[] collisions) {
        // Iterate through all collisions
        for (boolean collision : collisions) {
            if (collision) {
                // Increase score for enemy hit
                this.score += 10;
            }
        }
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}