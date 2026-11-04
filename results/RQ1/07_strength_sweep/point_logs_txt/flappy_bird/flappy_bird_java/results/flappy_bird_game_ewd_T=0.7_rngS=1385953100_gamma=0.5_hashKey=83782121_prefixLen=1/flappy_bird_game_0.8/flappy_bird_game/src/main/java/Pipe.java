/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe */
    private int topPipeHeight;
    
    /** The height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** The minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** Indicates if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Creates a new pipe at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passed = false;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random pipe heights.
     */
    public void generate() {
        // Generate a random height for the top pipe
        int randomHeight = MIN_PIPE_HEIGHT + 
                          (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the bottom pipe height based on the gap and random top height
        this.topPipeHeight = randomHeight;
        this.bottomPipeHeight = 400 - randomHeight - GAP_SIZE;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     * 
     * @return true if the pipe is no longer visible on screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     *
     * @return the gap size
     */
    public static int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}