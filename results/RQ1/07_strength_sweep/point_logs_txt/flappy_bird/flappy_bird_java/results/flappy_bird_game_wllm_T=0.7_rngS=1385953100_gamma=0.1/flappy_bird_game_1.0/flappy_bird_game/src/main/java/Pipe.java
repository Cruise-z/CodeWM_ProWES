/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Speed at which pipes move from right to left */
    private static final int PIPE_SPEED = 3;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap position of the pipe (y-coordinate of top pipe's bottom edge) */
    private int gapPosition;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with a random gap.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapPosition = (int)(Math.random() * 200) + 100; // Random gap position between 100 and 300
        this.passed = false;
        calculatePipeHeights();
    }
    
    /**
     * Calculate the heights of top and bottom pipes based on gap position.
     */
    private void calculatePipeHeights() {
        this.topPipeHeight = this.gapPosition;
        this.bottomPipeHeight = 600 - this.gapPosition - DEFAULT_GAP_SIZE; // Assuming screen height is 600
    }
    
    /**
     * Move the pipe to the left.
     * This method updates the pipe's x-position based on speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generate a new pipe with a random gap position.
     * This method resets the pipe to the right side of the screen with a new random gap.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapPosition = (int)(Math.random() * 200) + 100; // Random gap position between 100 and 300
        this.passed = false;
        calculatePipeHeights();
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
     * Get the gap position of the pipe.
     *
     * @return gap position of the pipe
     */
    public int getGapPosition() {
        return gapPosition;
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
     * Check if the pipe has been passed by the bird.
     *
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Mark the pipe as passed.
     */
    public void setPassed() {
        this.passed = true;
    }
}