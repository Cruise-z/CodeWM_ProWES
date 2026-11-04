/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** The x-position of the pipe */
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
    private static final int MAX_PIPE_HEIGHT = 400;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at the right edge of the screen with random height.
     */
    public Pipe() {
        this.xPosition = 800.0;
        generate();
        this.passedBird = false;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new random pipe height.
     * The top pipe height is randomly chosen between MIN_PIPE_HEIGHT and MAX_PIPE_HEIGHT,
     * and the bottom pipe height is calculated to maintain the GAP_SIZE.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the bottom pipe height to maintain the gap
        this.bottomPipeHeight = 600 - topPipeHeight - GAP_SIZE;
        
        // Reset the passed flag when generating a new pipe
        this.passedBird = false;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     * This is used to update the score when the bird successfully passes a pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean getPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the passedBird flag to indicate that the bird has passed this pipe.
     */
    public void setPassedBird() {
        this.passedBird = true;
    }
    
    /**
     * Gets the x-position of the pipe.
     *
     * @return the x-position of the pipe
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
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap size between the top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return GAP_SIZE;
    }
}