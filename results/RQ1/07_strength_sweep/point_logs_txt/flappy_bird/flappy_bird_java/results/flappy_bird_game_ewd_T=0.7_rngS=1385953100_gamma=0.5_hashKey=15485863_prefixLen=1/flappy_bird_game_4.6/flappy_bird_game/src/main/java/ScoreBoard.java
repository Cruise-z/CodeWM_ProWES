/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on passed pipes.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when a pipe is passed.
     * 
     * @param passedPipe the pipe that was passed by the bird
     */
    public void updateScore(Pipe passedPipe) {
        if (!passedPipe.isPassed()) {
            score++;
            passedPipe.setPassed();
        }
    }
    
    /**
     * Get the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}