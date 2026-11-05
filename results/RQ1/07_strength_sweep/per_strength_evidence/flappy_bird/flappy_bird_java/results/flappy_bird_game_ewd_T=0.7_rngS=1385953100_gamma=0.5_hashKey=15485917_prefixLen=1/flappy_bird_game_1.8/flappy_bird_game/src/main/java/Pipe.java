/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which the pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 350;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomPipeY;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird. */
    private boolean passedBird;
    
    /**
     * Creates a new Pipe instance at the specified x-position.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new random pipe configuration.
     * The top pipe height is randomly chosen within valid bounds,
     * and the bottom pipe is calculated accordingly.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_TOP_PIPE_HEIGHT + 
                            (int)(Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT));
        
        // Calculate the bottom pipe's y position and height
        this.bottomPipeY = topPipeHeight + PIPE_GAP;
        this.bottomPipeHeight = 400 - bottomPipeY;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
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
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        this.passedBird = true;
    }
}