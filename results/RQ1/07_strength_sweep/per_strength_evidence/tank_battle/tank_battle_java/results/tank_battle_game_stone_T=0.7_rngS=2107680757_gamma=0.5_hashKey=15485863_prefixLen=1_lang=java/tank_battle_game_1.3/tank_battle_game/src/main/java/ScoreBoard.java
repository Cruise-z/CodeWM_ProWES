/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Constants for scoring
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;
    private static final int POINTS_PER_BULLET_OFF_MAP = 10;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on detected collisions.
     * 
     * @param collisions array indicating which entities have collided
     */
    public void updateScore(boolean[] collisions) {
        if (collisions == null) {
            return;
        }
        
        // Process each collision to update score accordingly
        for (int i = 0; i < collisions.length; i++) {
            if (collisions[i]) {
                // In a real implementation, we would need to know what type of collision occurred
                // For now, we'll apply a simple scoring rule:
                // - Enemy destroyed: 100 points
                // - Player hit: 50 points  
                // - Bullet off map: 10 points
                
                // Since we don't have detailed collision information here,
                // we'll assume all collisions result in points for demonstration purposes
                this.score += POINTS_PER_ENEMY_DESTROYED;
            }
        }
    }
    
    /**
     * Gets the current game score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}