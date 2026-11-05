/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and retrieving the current score.
 */
public class Score {
    private int score;
    
    /**
     * Constructs a new Score with initial score of 0.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score by incrementing it by 1.
     */
    public void update() {
        score++;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}