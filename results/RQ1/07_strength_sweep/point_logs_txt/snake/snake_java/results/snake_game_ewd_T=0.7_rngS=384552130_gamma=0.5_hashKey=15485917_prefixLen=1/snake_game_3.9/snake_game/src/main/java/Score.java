/**
 * Score class represents the scoring system in the game.
 * It handles score updates and maintains the current score.
 */
public class Score {
    /** The current score value */
    private int score;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score when food is consumed.
     * Adds points for each food item eaten.
     */
    public void update() {
        score += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getValue() {
        return score;
    }
}