/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring rules for the tank game.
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
     * Updates the score based on game events.
     * This method checks for destroyed tanks and increases the score accordingly.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Check if player tank is destroyed
        if (player != null && player.getHealth() <= 0) {
            // Player destroyed - decrease score
            this.score -= 100;
        }
        
        // Check for destroyed enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed - increase score
                this.score += 100;
            }
        }
    }

    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the game.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}