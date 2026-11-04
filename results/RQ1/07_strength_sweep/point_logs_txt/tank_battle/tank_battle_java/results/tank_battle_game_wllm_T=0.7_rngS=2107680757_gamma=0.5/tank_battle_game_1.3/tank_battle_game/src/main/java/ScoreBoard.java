/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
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
     * This method handles scoring for hits on enemy tanks and other game events.
     * 
     * @param game The game instance containing all entities and game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player has been hit
        if (player.getHealth() <= 0) {
            // Player is destroyed - subtract points
            score -= 50;
        }
        
        // Check for destroyed enemies
        for (Tank enemy : enemies) {
            if (enemy.getHealth() <= 0) {
                // Enemy is destroyed - add points
                score += 100;
            }
        }
        
        // Bonus points for clearing all enemies
        boolean allEnemiesDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        if (allEnemiesDestroyed && enemies.length > 0) {
            score += 500; // Bonus for clearing all enemies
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