/**
 * ScoreBoard class keeps track of the game score.
 * It implements scoring logic for game events such as tank destruction.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on detected events.
     * This method can be extended to handle different types of scoring events.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // various game events and update the score accordingly
        // For now, we'll just keep the score as is
        // In a real game, this might involve checking for destroyed tanks
        // and updating the score based on the number of enemies destroyed
    }

    /**
     * Adds points to the current score.
     * 
     * @param points the points to be added
     */
    public void addPoints(int points) {
        this.score += points;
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

    /**
     * Updates score when an enemy tank is destroyed.
     * 
     * @param enemyCount number of enemies destroyed
     */
    public void updateScoreForEnemyDestroy(int enemyCount) {
        this.score += enemyCount * POINTS_PER_ENEMY_DESTROYED;
    }

    /**
     * Updates score when player is hit.
     */
    public void updateScoreForPlayerHit() {
        this.score += POINTS_PER_PLAYER_HIT;
    }
}