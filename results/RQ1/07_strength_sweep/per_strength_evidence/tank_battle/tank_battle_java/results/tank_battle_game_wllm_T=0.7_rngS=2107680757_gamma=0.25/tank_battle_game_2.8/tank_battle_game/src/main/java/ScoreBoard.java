/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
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
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score
     * when certain events occur (like destroying an enemy tank).
     * 
     * @param game The game instance containing current game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        
        // Check for destroyed enemies and update score
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increase score when enemy is destroyed
                score += 100;
            }
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}