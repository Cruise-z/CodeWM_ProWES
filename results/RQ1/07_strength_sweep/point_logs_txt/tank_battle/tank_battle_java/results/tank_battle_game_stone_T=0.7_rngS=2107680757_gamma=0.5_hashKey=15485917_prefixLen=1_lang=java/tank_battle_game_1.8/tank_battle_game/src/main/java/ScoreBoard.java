/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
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
     * Updates the game score based on game events.
     * This method implements the core scoring logic for the tank game.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player tank has been destroyed
        if (player != null && player.getHealth() <= 0) {
            // Player destroyed - subtract points
            this.score -= 100;
        }
        
        // Check if any enemy tanks have been destroyed
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed - add points
                this.score += 100;
            }
        }
        
        // Bonus points for destroying multiple enemies in sequence
        // This is a simplified implementation - in a real game this would track
        // consecutive kills and apply multipliers
        // For now, we'll just add a fixed bonus for each destroyed enemy
        int destroyedEnemies = 0;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                destroyedEnemies++;
            }
        }
        
        // Award bonus points for destroying multiple enemies
        if (destroyedEnemies > 1) {
            this.score += (destroyedEnemies - 1) * 50;
        }
        
        // Bonus points for clearing all enemies
        boolean allEnemiesDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        if (allEnemiesDestroyed) {
            this.score += 500;
        }
        
        // Penalty for shooting too many bullets
        // This is a simple implementation - in a real game this would track
        // bullet usage and apply penalties
        if (bullets != null && bullets.length > 20) {
            this.score -= 10;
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