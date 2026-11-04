/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destruction.
 */
public class ScoreBoard {
    
    /** Current score of the game */
    private int score;
    
    /** Points awarded for destroying an enemy tank */
    private static final int ENEMY_DESTROYED_POINTS = 100;
    
    /** Points deducted for player tank damage */
    private static final int PLAYER_DAMAGE_PENALTY = 10;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would take into account
     * various game events like enemy destruction, player damage, etc.
     */
    public void updateScore() {
        // In a simple implementation, we could just increment score
        // For now, this method is kept minimal as per the design
        // More complex scoring logic can be added here
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points Points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Subtracts points from the current score.
     * 
     * @param points Points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}