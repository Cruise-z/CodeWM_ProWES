/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic based on collision events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int SCORE_PER_ENEMY_DESTROYED = 100;
    private static final int SCORE_PER_PLAYER_HIT = 50;
    private static final int SCORE_PER_BOUNDARY_HIT = 10;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on collision events.
     * 
     * @param collisions array of collision results to process
     */
    public void updateScore(CollisionDetector.CollisionResult[] collisions) {
        if (collisions == null) {
            return;
        }
        
        for (CollisionDetector.CollisionResult collision : collisions) {
            if (collision == null) {
                continue;
            }
            
            switch (collision.getType()) {
                case BULLET_ENEMY:
                    // Award points when an enemy is hit by a bullet
                    this.score += SCORE_PER_ENEMY_DESTROYED;
                    break;
                case BULLET_PLAYER:
                    // Deduct points when player is hit by a bullet
                    this.score -= SCORE_PER_PLAYER_HIT;
                    break;
                case BULLET_BOUNDARY:
                    // Award points when bullet hits boundary
                    this.score += SCORE_PER_BOUNDARY_HIT;
                    break;
                case PLAYER_ENEMY:
                    // Deduct points when player collides with enemy
                    this.score -= SCORE_PER_PLAYER_HIT;
                    break;
                default:
                    // Ignore unknown collision types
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
        return this.score;
    }
}