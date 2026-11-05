/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each scored pipe. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param passedPipe the pipe that was passed by the bird
     */
    public void updateScore(Pipe passedPipe) {
        if (!passedPipe.isPassedBird()) {
            this.score += SCORE_INCREMENT;
            passedPipe.markAsPassed();
        }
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