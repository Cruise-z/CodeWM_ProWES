/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;

    /**
     * Constructor to initialize the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @param screenWidth the width of the screen
     * @param screenHeight the height of the screen
     * @return true if score was updated, false otherwise
     */
    public boolean updateScore(Bird bird, Pipe pipe, int screenWidth, int screenHeight) {
        // Check if the bird has passed the pipe
        // Bird is considered to have passed the pipe if it crosses the pipe's x position
        if (bird.getX() > pipe.getX() + pipe.getWidth()) {
            score++;
            return true;
        }
        return false;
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
        this.score = DEFAULT_SCORE;
    }
}