/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * This method checks for destroyed tanks and increases the score accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Check if player tank is destroyed
        if (player != null && player.getHealth() <= 0) {
            // Player destroyed - decrease score
            score -= 100;
        }
        
        // Check for destroyed enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed - increase score
                score += 100;
            }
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
}