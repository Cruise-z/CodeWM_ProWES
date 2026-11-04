/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * This method processes the game state to determine score changes.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Check if player is destroyed
        if (player.getHealth() <= 0) {
            // Player destroyed - subtract points
            score -= 100;
        }
        
        // Check for destroyed enemies
        for (Tank enemy : enemies) {
            if (enemy.getHealth() <= 0) {
                // Enemy destroyed - add points
                score += 50;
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