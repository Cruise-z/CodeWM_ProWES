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
    
    /** The y-coordinate of the top pipe's bottom edge. */
    private double topPipeBottomY;
    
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
     * Generates a new random pipe configuration.
     */
    public void generate() {
        // Generate a random height for the top pipe within allowed bounds
        this.topPipeHeight = MIN_TOP_PIPE_HEIGHT + 
                            (int)(Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT));
        
        // Calculate positions for top and bottom pipes
        this.topPipeBottomY = this.topPipeHeight;
        this.bottomPipeTopY = this.topPipeHeight + PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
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
     * Gets the width of the pipe.
     * 
     * @return the pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the y-coordinate of the top pipe's bottom edge.
     * 
     * @return the top pipe bottom y-coordinate
     */
    public double getTopPipeBottomY() {
        return topPipeBottomY;
    }
    
    /**
     * Gets the y-coordinate of the bottom pipe's top edge.
     * 
     * @return the bottom pipe top y-coordinate
     */
    public double getBottomPipeTopY() {
        return bottomPipeTopY;
    }
    
    /**
     * Checks if the pipe has passed the bird for scoring purposes.
     * 
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the passedBird flag to indicate that the bird has passed this pipe.
     */
    public void setPassedBird() {
        this.passedBird = true;
    }
}