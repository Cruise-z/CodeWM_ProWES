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
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score
     * based on collisions and other game events.
     * 
     * @param game The game instance containing current game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Simple scoring logic:
        // - Each enemy destroyed adds 10 points
        // - Each bullet that hits something adds 5 points
        
        // Check if any enemies were destroyed (health <= 0)
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                score += 10;
            }
        }
        
        // Check if any bullets were removed due to hitting something
        // This is a simplified approach - in a real game we'd track this better
        // For now, we assume each bullet that gets removed contributes to score
        // This is just an example implementation - actual implementation would depend
        // on how bullet removal is tracked in the game
        
        // Reset the score to 0 if it goes below 0 (optional safety measure)
        if (score < 0) {
            score = 0;
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score.
     * 
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}