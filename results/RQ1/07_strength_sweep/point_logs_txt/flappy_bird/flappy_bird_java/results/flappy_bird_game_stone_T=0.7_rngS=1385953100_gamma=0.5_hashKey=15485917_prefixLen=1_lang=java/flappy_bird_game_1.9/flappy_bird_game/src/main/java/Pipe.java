/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles pipe generation, movement, and position.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 52;
    
    /** The speed at which the pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 300;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomPipeY;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird. */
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
     * Generates new pipe heights for the top and bottom pipes.
     * The top pipe height is randomly generated within valid bounds,
     * and the bottom pipe height is calculated based on the pipe gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = (int) (Math.random() * 
            (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT + 1)) + MIN_TOP_PIPE_HEIGHT;
        
        // Calculate the bottom pipe's y position and height
        this.bottomPipeY = topPipeHeight + PIPE_GAP;
        this.bottomPipeHeight = 400 - topPipeHeight - PIPE_GAP;
        
        // Reset the passed flag when generating a new pipe
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it horizontally.
     * When the pipe moves off-screen to the left, it regenerates.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
        
        // Regenerate pipe when it moves off screen
        if (xPosition < -PIPE_WIDTH) {
            xPosition = 400; // Reset x position to right edge of screen
            generate();
        }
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
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the y-coordinate of the bottom pipe.
     *
     * @return the bottom pipe y-coordinate
     */
    public double getBottomPipeY() {
        return bottomPipeY;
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
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}