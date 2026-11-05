/**
 * ScoreBoard class keeps track of the game score.
 * This class handles updating the score based on game events.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_PENALTY = 50;
    private static final int BOUNDARY_COLLISION_PENALTY = 25;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on collision results.
     * 
     * @param collisions array of collision results to process
     */
    public void updateScore(CollisionDetector.CollisionResult[] collisions) {
        if (collisions == null) {
            return;
        }
        
        for (CollisionDetector.CollisionResult collision : collisions) {
            switch (collision.getType()) {
                case BULLET_ENEMY:
                    // Award points for destroying an enemy
                    score += ENEMY_DESTROYED_POINTS;
                    break;
                case BULLET_PLAYER:
                    // Penalize for being hit by a bullet
                    score -= PLAYER_HIT_PENALTY;
                    break;
                case TANK_BOUNDARY:
                    // Penalize for hitting map boundaries
                    score -= BOUNDARY_COLLISION_PENALTY;
                    break;
                default:
                    // Unknown collision type, ignore
                    break;
            }
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}