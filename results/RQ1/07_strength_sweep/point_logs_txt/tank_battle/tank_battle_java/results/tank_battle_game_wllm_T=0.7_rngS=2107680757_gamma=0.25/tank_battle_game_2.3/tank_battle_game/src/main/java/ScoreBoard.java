/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method handles scoring for killing enemies and taking damage.
     */
    public void updateScore() {
        // In a more complex implementation, this would check game state
        // and update score accordingly based on events like enemy kills or player hits
        // For now, we'll leave this empty as the actual scoring logic
        // would be implemented in the Game class based on collision events
    }

    /**
     * Adds points to the current score.
     * 
     * @param points Points to be added to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtracts points from the current score.
     * 
     * @param points Points to be subtracted from the score
     */
    public void subtractPoints(int points) {
        this.score -= points;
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
     * 
     * @param enemyCount Number of enemies killed (for potential multi-kill bonuses)
     */
    public void awardEnemyKill(int enemyCount) {
        int points = enemyCount * POINTS_PER_ENEMY_KILLED;
        addPoints(points);
    }

    /**
     * Applies penalty for player being hit.
     */
    public void applyPlayerHitPenalty() {
        subtractPoints(POINTS_PER_PLAYER_HIT);
    }
}