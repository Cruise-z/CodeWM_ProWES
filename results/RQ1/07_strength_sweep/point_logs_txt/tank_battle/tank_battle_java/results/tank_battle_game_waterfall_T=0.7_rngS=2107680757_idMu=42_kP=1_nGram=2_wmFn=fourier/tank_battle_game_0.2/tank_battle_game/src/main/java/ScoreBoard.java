/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rules for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method currently increments the score when an enemy tank is destroyed.
     * 
     * @param game the Game instance containing game state
     */
    public void updateScore(Game game) {
        // Get all game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check each enemy tank for destruction
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increase score when enemy is destroyed
                this.score += 100;
            }
        }
        
        // Check if player is destroyed
        if (player != null && player.getHealth() <= 0) {
            // Decrease score when player is destroyed
            this.score -= 50;
        }
    }

    /**
     * Get the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}