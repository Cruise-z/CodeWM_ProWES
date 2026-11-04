/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destruction.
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
     * Currently, this implementation increases score when an enemy tank is destroyed.
     *
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check each enemy tank for destruction
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increase score when enemy is destroyed
                this.score += 100;
                
                // Reset enemy tank (in a real implementation, 
                // you might want to respawn or remove it completely)
                enemy.setHealth(100);
            }
        }
        
        // Check if player is destroyed
        if (player != null && player.getHealth() <= 0) {
            // Decrease score when player is destroyed
            this.score -= 50;
            
            // Reset player tank (in a real implementation, 
            // you might want to respawn or end the game)
            player.setHealth(100);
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
     * Sets the score to a new value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}