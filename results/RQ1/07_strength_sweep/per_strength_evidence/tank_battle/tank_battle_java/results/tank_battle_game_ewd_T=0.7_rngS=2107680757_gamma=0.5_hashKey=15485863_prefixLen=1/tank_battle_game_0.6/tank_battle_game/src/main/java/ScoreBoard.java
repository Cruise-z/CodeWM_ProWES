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
     * In this implementation, score increases when an enemy tank is destroyed.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        
        // Check for destroyed enemies and update score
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