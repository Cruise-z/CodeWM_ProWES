/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions.
     * Increases score when an enemy tank is destroyed.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check if player is dead
        if (player.getHealth() <= 0) {
            // Player death might have consequences, but for now we just check enemy deaths
        }
        
        // Check each enemy tank for destruction
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed, increase score
                this.score += 100;
            }
        }
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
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