/**
 * Represents a pipe pair in the Flappy Bird game.
 * This class handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The gap size between top and bottom pipes. */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** The minimum height for pipes. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes. */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** The y-position of the top pipe. */
    private int topPipeY;
    
    /** The y-position of the bottom pipe. */
    private int bottomPipeY;
    
    /** Indicates if the pipe has passed the bird. */
    private boolean passed;
    
    /**
     * Creates a new Pipe instance at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates new pipe heights and positions.
     */
    public void generate() {
        // Generate random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + 
            (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate bottom pipe height to maintain gap
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        
        // Set pipe positions
        this.topPipeY = 0;
        this.bottomPipeY = topPipeHeight + GAP_SIZE;
    }
    
    /**
     * Updates the pipe's position.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off-screen.
     * 
     * @return true if the pipe has moved off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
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
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the y-position of the top pipe.
     * 
     * @return the top pipe y-position
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y-position of the bottom pipe.
     * 
     * @return the bottom pipe y-position
     */
    public int getBottomPipeY() {
        return bottomPipeY;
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
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}