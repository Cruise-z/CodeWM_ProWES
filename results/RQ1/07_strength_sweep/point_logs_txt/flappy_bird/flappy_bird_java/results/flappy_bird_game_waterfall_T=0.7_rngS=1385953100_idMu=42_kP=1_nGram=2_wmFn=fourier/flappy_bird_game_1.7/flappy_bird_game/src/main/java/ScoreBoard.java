/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It handles updating and retrieving the current score.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The initial score when the game starts */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructs a new ScoreBoard object with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever the bird successfully passes a pipe.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}