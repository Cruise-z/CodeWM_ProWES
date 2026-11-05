/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_PENALTY = 50;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method checks for destroyed enemies and penalizes player hits.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get references to game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check if player was hit
        if (player != null && player.getHealth() < 100) { // Assuming health decreases when hit
            this.score -= PLAYER_HIT_PENALTY;
        }
        
        // Check for destroyed enemies
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            
            // Skip dead enemies
            if (enemy == null || enemy.isAlive()) {
                continue;
            }
            
            // Add points for destroying an enemy
            this.score += ENEMY_DESTROYED_POINTS;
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

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}