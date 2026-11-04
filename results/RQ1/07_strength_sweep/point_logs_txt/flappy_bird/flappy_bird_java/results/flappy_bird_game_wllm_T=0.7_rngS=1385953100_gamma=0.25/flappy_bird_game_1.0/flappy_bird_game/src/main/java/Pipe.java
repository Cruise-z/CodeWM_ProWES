/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning within the game.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move from right to left */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed at which the pipe moves */
    private int pipeSpeed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left based on its speed.
     * This method updates the pipe's position on each game tick.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Generate a new pipe with random height for the gap.
     * This method creates a new pipe configuration with randomized heights.
     */
    public void generate() {
        // Randomly determine the height of the top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gapSize;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Get the current x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the gap size between top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Get the speed of the pipe movement.
     *
     * @return the pipe speed
     */
    public int getPipeSpeed() {
        return pipeSpeed;
    }
    
    /**
     * Get the height of the top pipe.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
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
}