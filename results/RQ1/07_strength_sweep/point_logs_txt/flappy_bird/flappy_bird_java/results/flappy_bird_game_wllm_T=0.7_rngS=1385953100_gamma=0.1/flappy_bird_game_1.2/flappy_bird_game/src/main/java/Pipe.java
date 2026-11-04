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
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with random gap.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.passed = false;
        generate();
    }
    
    /**
     * Generate new pipe positions with a random gap.
     * This method calculates the heights of top and bottom pipes.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int topHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate bottom pipe height based on top pipe height and gap size
        this.topPipeHeight = topHeight;
        this.bottomPipeHeight = 400 - topHeight - gapSize;
    }
    
    /**
     * Move the pipe to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Get the x position of the pipe.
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
     * Get the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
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
    public void markAsPassed() {
        passed = true;
    }
    
    /**
     * Check if the pipe is off-screen.
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}