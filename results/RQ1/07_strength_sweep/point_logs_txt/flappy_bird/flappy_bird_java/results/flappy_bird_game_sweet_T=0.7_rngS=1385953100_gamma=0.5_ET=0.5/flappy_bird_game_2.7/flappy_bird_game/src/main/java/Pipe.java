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
    
    /** Indicates if the pipe has passed the bird */
    private boolean passed = false;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }
    
    /**
     * Generates random heights for the top and bottom pipes.
     * Ensures that the gap is properly maintained and pipes stay within bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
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
     * Gets the width of the pipe.
     * 
     * @return the width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed status of the pipe.
     * 
     * @param passed the new passed status
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
    
    /**
     * Checks if the pipe is off-screen (to the left).
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
    }
}