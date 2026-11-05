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
    
    /** The y-coordinate of the bottom pipe's top edge. */
    private double bottomPipeTopY;
    
    /** Indicates whether the pipe has passed the bird for scoring. */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates a new pipe with random height.
     */
    public void generate() {
        // Generate a random height for the top pipe within valid bounds
        this.topPipeHeight = MIN_TOP_PIPE_HEIGHT + 
                            (int)(Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT));
        
        // Calculate the y-coordinate of the bottom pipe's top edge
        this.bottomPipeTopY = topPipeHeight + PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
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
     * Gets the y-coordinate of the bottom pipe's top edge.
     * 
     * @return the y-coordinate
     */
    public double getBottomPipeTopY() {
        return bottomPipeTopY;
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
     * Gets the pipe gap size.
     * 
     * @return the pipe gap
     */
    public int getPipeGap() {
        return PIPE_GAP;
    }
    
    /**
     * Checks if the pipe has been passed by the bird for scoring.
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