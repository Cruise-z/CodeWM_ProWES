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
     * when certain events occur (like destroying an enemy tank).
     * 
     * @param game The game instance containing current game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Simple scoring logic:
        // - Each destroyed enemy gives 100 points
        // - Each bullet that hits something gives 10 points
        
        // Check for destroyed enemies and award points
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                score += 100;
            }
        }
        
        // Check for bullets that hit something (this would be handled in collision detection)
        // For simplicity in this basic implementation, we're just tracking enemy destruction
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
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}