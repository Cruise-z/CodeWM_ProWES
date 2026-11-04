/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_KILL_POINTS = 100;
    private static final int PLAYER_DAMAGE_PENALTY = 10;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method implements the core scoring rules of the game.
     */
    public void updateScore() {
        // In a more complex implementation, this method would
        // process game events and update the score accordingly
        // For now, we'll just keep the score as is
        // In a real game, this might be triggered by collision events
    }

    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtracts points from the current score.
     * 
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score = Math.max(0, this.score - points);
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

    /**
     * Awards points for killing an enemy tank.
     * 
     * @param enemyCount number of enemies killed
     */
    public void awardKillPoints(int enemyCount) {
        this.score += enemyCount * ENEMY_KILL_POINTS;
    }

    /**
     * Applies penalty for player damage.
     */
    public void applyDamagePenalty() {
        this.score = Math.max(0, this.score - PLAYER_DAMAGE_PENALTY);
    }
}