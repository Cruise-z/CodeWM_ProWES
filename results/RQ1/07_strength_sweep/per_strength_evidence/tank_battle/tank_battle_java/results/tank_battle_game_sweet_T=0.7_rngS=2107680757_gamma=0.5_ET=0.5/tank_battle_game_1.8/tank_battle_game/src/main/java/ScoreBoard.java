/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method handles scoring when tanks are destroyed or other game events occur.
     *
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check if player is destroyed
        if (player != null && player.getHealth() <= 0) {
            // Player destroyed - subtract points or handle accordingly
            // For simplicity, we'll just reset the score in this basic implementation
            score = 0;
        }
        
        // Check for destroyed enemies
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed - add points
                score += 100;
            }
        }
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}