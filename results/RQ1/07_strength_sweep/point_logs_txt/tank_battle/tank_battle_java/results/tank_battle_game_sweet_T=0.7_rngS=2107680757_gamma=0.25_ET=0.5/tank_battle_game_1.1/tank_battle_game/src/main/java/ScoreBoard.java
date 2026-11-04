/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on collision events detected by the CollisionDetector.
 */
public class ScoreBoard {
    // Current game score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on collision events.
     * 
     * @param collisions list of collision strings detected by CollisionDetector
     */
    public void updateScore(java.util.List<String> collisions) {
        // Iterate through all collisions and update score accordingly
        for (String collision : collisions) {
            switch (collision) {
                case "player_bullet_hit_enemy":
                    // Award points for hitting an enemy
                    this.score += 100;
                    break;
                case "enemy_bullet_hit_player":
                    // Deduct points for being hit by enemy
                    this.score -= 50;
                    break;
                case "bullet_out_of_bounds":
                    // Deduct points for missed shots
                    this.score -= 10;
                    break;
                default:
                    // Ignore unknown collision types
                    break;
            }
        }
    }

    /**
     * Gets the current game score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}