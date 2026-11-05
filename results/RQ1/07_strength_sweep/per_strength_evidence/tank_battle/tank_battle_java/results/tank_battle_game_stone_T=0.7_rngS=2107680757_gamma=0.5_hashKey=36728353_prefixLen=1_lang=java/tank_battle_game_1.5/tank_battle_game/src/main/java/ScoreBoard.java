/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Constants for scoring
    private static final int SCORE_PER_ENEMY_DESTROYED = 100;
    private static final int SCORE_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method checks for destroyed enemies and updates the score accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get references to game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Check if player was hit and deduct points
        if (player != null && !player.isAlive()) {
            this.score += SCORE_PER_PLAYER_HIT;
        }
        
        // Check for destroyed enemies and award points
        for (Tank enemy : enemies) {
            if (enemy != null && !enemy.isAlive()) {
                this.score += SCORE_PER_ENEMY_DESTROYED;
            }
        }
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}