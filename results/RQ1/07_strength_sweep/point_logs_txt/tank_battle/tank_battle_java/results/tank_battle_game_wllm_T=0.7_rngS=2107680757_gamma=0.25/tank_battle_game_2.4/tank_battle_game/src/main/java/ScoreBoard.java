/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -10;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method handles scoring for killing enemies and taking damage.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // game events and update the score accordingly
        // For now, we'll leave it as a placeholder
    }

    /**
     * Adds points to the current score.
     * 
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to the default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Awards points for killing an enemy tank.
     */
    public void awardKillReward() {
        this.score += POINTS_PER_ENEMY_KILLED;
    }

    /**
     * Deducts points for taking damage.
     */
    public void deductDamagePenalty() {
        this.score += POINTS_PER_PLAYER_HIT;
    }
}