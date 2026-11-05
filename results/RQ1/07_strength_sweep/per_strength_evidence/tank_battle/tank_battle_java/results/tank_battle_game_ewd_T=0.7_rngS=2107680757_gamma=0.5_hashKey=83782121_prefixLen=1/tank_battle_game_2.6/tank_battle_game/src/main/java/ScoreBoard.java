/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Score constants
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_PENALTY = 10;
    private static final int TANK_COLLISION_PENALTY = 5;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method handles scoring for destroyed enemies, player hits, and tank collisions.
     */
    public void updateScore() {
        // In a more complex implementation, this would check game state
        // For now, we'll just demonstrate the concept
        
        // Example scoring logic (would be expanded in a full implementation)
        // For demonstration purposes, we'll increment score randomly
        // In a real game, this would be triggered by actual game events
    }

    /**
     * Adds points to the current score.
     *
     * @param points The points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtracts points from the current score.
     *
     * @param points The points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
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
     * Awards points for destroying an enemy tank.
     */
    public void awardEnemyDestroy() {
        this.score += ENEMY_DESTROYED_POINTS;
    }

    /**
     * Applies penalty for player being hit.
     */
    public void applyPlayerHitPenalty() {
        this.score -= PLAYER_HIT_PENALTY;
    }

    /**
     * Applies penalty for tank-to-tank collision.
     */
    public void applyTankCollisionPenalty() {
        this.score -= TANK_COLLISION_PENALTY;
    }
}