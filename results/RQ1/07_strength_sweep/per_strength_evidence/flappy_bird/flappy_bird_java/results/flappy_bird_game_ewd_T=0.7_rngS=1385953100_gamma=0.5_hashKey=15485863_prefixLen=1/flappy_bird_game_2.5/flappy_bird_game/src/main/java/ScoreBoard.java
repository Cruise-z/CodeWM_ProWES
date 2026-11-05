/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructs a new ScoreBoard with default initial score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }
    
    /**
     * Updates the score based on the game state.
     * 
     * @param pipes list of pipes to check for passing
     * @param bird the bird object
     * @return current score after update
     */
    public int updateScore(java.util.List<Pipe> pipes, Bird bird) {
        int birdX = bird.getXPosition();
        
        for (Pipe pipe : pipes) {
            if (pipe.hasPassed(birdX)) {
                score++;
                pipe.markAsPassed();
            }
        }
        
        return score;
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
        this.score = DEFAULT_INITIAL_SCORE;
    }
}