/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on the current game state.
     * This method implements the scoring rules for the game.
     * 
     * @param game the game instance containing current state for score calculation
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player is dead (health <= 0)
        if (player != null && player.getHealth() <= 0) {
            // Player died, subtract points
            score -= 50;
        }
        
        // Check if any enemy is dead (health <= 0)
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy died, add points
                score += 100;
            }
        }
        
        // Check if any bullet went out of bounds or hit something
        // This is handled in CollisionDetector, but we can adjust score here if needed
        // For now, we just ensure score doesn't go below 0
        if (score < 0) {
            score = 0;
        }
    }
    
    /**
     * Gets the current score of the game.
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