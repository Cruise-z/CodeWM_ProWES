/**
 * Represents a pipe in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The gap size between the top and bottom pipes. */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 52;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** The minimum height for a pipe. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe. */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** Indicates whether the pipe has passed the bird for scoring purposes. */
    private boolean scored;
    
    /**
     * Constructs a new Pipe at the specified x-position.
     * The pipe heights are randomly generated within valid bounds.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.scored = false;
        generate();
    }
    
    /**
     * Generates random pipe heights for the top and bottom pipes.
     * Ensures that the gap between pipes is maintained and that pipes
     * stay within valid height constraints.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        
        // Reset the scored flag when generating a new pipe
        this.scored = false;
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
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
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has passed the bird for scoring purposes.
     *
     * @return true if the pipe has been scored, false otherwise
     */
    public boolean isScored() {
        return scored;
    }
    
    /**
     * Marks the pipe as scored after the bird has passed through it.
     */
    public void setScored() {
        this.scored = true;
    }
}