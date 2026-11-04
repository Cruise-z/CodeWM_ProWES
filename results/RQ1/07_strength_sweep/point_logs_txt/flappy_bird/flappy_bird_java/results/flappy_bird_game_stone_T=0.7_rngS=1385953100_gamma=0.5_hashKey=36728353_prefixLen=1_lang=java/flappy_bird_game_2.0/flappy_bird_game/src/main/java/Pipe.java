/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The gap size between the top and bottom pipes. */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Indicates whether the pipe has passed the bird for scoring. */
    private boolean scored;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     *
     * @param xPosition The initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.scored = false;
        generate();
    }
    
    /**
     * Updates the pipe's position to simulate movement.
     * Moves the pipe leftward at a constant speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The gap remains constant, but the individual pipe heights vary.
     */
    public void generate() {
        // Generate random height for the top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 600 - topPipeHeight - GAP_SIZE;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is no longer visible, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return The x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap size between the top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Checks if the pipe has been scored.
     *
     * @return true if the pipe has been scored, false otherwise
     */
    public boolean isScored() {
        return scored;
    }
    
    /**
     * Marks the pipe as scored.
     */
    public void setScored() {
        this.scored = true;
    }
}