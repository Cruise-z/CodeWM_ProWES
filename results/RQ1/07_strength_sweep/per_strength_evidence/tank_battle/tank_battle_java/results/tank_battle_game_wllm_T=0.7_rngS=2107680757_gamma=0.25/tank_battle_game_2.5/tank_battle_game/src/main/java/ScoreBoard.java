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
     * based on hits, kills, and other game events.
     * 
     * @param game The game instance containing current game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player has been hit and reduce score
        if (player != null && player.getHealth() <= 0) {
            // Player is dead, subtract points
            score -= 100;
        }
        
        // Check for destroyed enemies and increase score
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed, add points
                score += 50;
            }
        }
        
        // Bonus for clearing all enemies
        boolean allEnemiesDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        if (allEnemiesDestroyed && enemies.length > 0) {
            score += 1000;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}