/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The initial score value. */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructs a new ScoreBoard object with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes The list of pipes to check for passed pipes
     * @param bird The bird object to check against pipes
     */
    public void updateScore(java.util.List<Pipe> pipes, Bird bird) {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.markAsPassed();
                score++;
            }
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}