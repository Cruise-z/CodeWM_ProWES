/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * 
     * @param game The current game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player is dead
        if (player.getHealth() <= 0) {
            // Player lost, decrease score
            this.score -= 100;
        }
        
        // Check if any enemy is dead
        for (Tank enemy : enemies) {
            if (enemy.getHealth() <= 0) {
                // Enemy destroyed, increase score
                this.score += 50;
            }
        }
        
        // Check if any bullet was removed due to collision with enemy
        // This is a simplified approach - in a real implementation we would track
        // bullet removal more explicitly
        // For now, we assume bullets that hit enemies increase score
        // This requires tracking bullet hits which is not implemented here
        // We'll leave this as a placeholder for future enhancement
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}