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
     * Updates the score based on passed pipes.
     * 
     * @param pipes list of pipes that have been passed
     * @return current score after update
     */
    public int updateScore(java.util.List<Pipe> pipes) {
        // Count pipes that have been passed
        int passedCount = 0;
        for (Pipe pipe : pipes) {
            if (pipe.isPassed()) {
                passedCount++;
            }
        }
        
        // Update score based on number of passed pipes
        this.score = passedCount;
        
        return this.score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}