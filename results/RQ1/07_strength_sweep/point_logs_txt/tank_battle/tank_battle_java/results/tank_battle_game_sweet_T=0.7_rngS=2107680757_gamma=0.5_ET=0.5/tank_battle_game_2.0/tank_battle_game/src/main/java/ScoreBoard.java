/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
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
     * This method is called during the game loop to update the score
     * when enemies are destroyed or other scoring events occur.
     *
     * @param game the game instance containing current game state
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check if player is destroyed - game over condition
        if (player != null && player.getHealth() <= 0) {
            // Game over logic can be added here if needed
            // For now, we just ensure the game stops
            game.setRunning(false);
        }
        
        // Check for destroyed enemies and increment score
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increment score when an enemy is destroyed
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
    
    /**
     * Sets the score.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}