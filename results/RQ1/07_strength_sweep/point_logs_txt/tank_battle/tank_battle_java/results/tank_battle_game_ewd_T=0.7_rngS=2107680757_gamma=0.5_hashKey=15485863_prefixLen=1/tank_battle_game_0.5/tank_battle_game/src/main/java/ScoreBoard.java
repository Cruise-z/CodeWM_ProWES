/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring rules for the game.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if any enemy was destroyed (health <= 0)
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy != null && enemy.getHealth() <= 0) {
                // Award points for destroying an enemy
                score += 100;
            }
        }
        
        // Check if player was destroyed
        if (player != null && player.getHealth() <= 0) {
            // Penalty for player destruction or game over logic
            // For now, we don't deduct points but could implement game over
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}