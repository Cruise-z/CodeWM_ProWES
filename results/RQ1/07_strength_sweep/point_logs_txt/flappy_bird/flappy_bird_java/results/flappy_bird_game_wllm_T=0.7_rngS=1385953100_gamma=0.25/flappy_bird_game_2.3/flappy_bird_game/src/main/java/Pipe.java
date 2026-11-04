/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipe */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the pipes */
    private int gapSize;
    /** Speed of the pipe movement */
    private int speed;
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;

    /**
     * Constructor initializes the pipe at default position with random heights.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
        this.passed = false;
        // Initialize pipe heights randomly
        this.topPipeHeight = (int) (Math.random() * 200) + 50;
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gapSize;
    }

    /**
     * Move the pipe to the left.
     * This method updates the pipe's x position based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generate a new pipe with random heights.
     * This method resets the pipe to the right side of the screen
     * with new random heights for top and bottom pipes.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
        // Generate new random heights for the pipes
        this.topPipeHeight = (int) (Math.random() * 200) + 50;
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gapSize;
    }

    /**
     * Get the current x position of the pipe.
     * 
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the height of the top pipe.
     * 
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Get the height of the bottom pipe.
     * 
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Get the gap size between the pipes.
     * 
     * @return gap size between the pipes
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Check if the pipe has been passed by the bird.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Mark the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }

    /**
     * Check if the pipe is off-screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}