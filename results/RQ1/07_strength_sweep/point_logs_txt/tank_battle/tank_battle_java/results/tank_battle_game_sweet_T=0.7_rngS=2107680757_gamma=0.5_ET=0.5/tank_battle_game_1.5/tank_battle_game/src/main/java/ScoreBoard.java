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
     * This method handles scoring logic such as awarding points for destroying enemies.
     *
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Check if any enemy tanks are destroyed (health <= 0)
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                score += 100; // Award 100 points for each destroyed enemy
            }
        }
        
        // Check if player tank is destroyed
        if (player != null && player.getHealth() <= 0) {
            score -= 50; // Deduct 50 points for player destruction
        }
        
        // Check for bullets that hit targets (already handled in collision detection)
        // We could add additional scoring here if needed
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