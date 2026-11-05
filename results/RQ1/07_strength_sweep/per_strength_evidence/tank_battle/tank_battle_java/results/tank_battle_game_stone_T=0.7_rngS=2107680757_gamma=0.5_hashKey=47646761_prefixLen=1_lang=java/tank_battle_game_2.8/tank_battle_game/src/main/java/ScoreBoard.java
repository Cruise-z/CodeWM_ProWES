/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** Points awarded for hitting an enemy tank */
    private static final int ENEMY_HIT_POINTS = 100;
    
    /** Points deducted for being hit by a bullet */
    private static final int PLAYER_HIT_POINTS = -50;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * For example, when an enemy is hit or player is hit.
     * 
     * @param event The type of event that occurred
     */
    public void updateScore(String event) {
        switch (event) {
            case "enemy_hit":
                this.score += ENEMY_HIT_POINTS;
                break;
            case "player_hit":
                this.score += PLAYER_HIT_POINTS;
                break;
            default:
                // No change in score for unknown events
                break;
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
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