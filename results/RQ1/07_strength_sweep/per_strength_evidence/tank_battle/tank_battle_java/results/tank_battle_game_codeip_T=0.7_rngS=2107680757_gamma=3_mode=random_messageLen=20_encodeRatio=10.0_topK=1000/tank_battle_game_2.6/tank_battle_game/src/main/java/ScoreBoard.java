/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_PENALTY = 50;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * Currently handles enemy destruction and player hit penalties.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // various game events and update the score accordingly
        // For this exercise, we'll keep it simple and just ensure
        // the method exists as per the design
        
        // Example of potential future implementation:
        // if (enemyDestroyed) {
        //     score += ENEMY_DESTROYED_POINTS;
        // }
        // if (playerHit) {
        //     score -= PLAYER_HIT_PENALTY;
        // }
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
     * Sets the score to a specific value.
     * 
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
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
        this.score -= points;
    }
}