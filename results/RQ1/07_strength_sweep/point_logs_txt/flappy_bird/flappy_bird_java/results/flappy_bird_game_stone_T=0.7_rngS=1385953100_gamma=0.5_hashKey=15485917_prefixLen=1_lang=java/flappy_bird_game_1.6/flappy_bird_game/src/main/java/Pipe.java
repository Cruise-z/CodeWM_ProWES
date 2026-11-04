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
    
    /** The speed at which the pipe moves horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe. */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** The y-coordinate of the top pipe. */
    private int topPipeY;
    
    /** The y-coordinate of the bottom pipe. */
    private int bottomPipeY;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Whether the pipe has passed the bird. */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates new pipe heights.
     */
    public void generate() {
        // Generate a random height for the top pipe within bounds
        this.topPipeHeight = MIN_PIPE_HEIGHT + 
            (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the y-coordinates and heights of both pipes
        this.topPipeY = 0;
        this.bottomPipeY = topPipeHeight + PIPE_GAP;
        this.bottomPipeHeight = 400 - topPipeHeight - PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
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
     * Gets the y-coordinate of the top pipe.
     * 
     * @return the top pipe y-coordinate
     */
    public int getTopPipeY() {
        return topPipeY;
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
     * Gets the y-coordinate of the bottom pipe.
     * 
     * @return the bottom pipe y-coordinate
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
     * Checks if the bird has passed this pipe.
     * 
     * @return true if the bird has passed the pipe, false otherwise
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