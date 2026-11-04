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
    
    /** The minimum height for a pipe. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe. */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** The y-coordinate of the top pipe's bottom edge. */
    private double topPipeBottomY;
    
    /** The y-coordinate of the bottom pipe's top edge. */
    private double bottomPipeTopY;
    
    /** Indicates whether the pipe has passed the bird. */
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
     * Generates a new random pipe height.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + 
            (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the positions of the top and bottom pipes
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
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return the width in pixels
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between the top and bottom pipes.
     * 
     * @return the pipe gap in pixels
     */
    public static int getPipeGap() {
        return PIPE_GAP;
    }
    
    /**
     * Gets the y-coordinate of the top pipe's bottom edge.
     * 
     * @return the y-coordinate
     */
    public double getTopPipeBottomY() {
        return topPipeBottomY;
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
     * Checks if the pipe has passed the bird.
     * 
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets whether the pipe has passed the bird.
     * 
     * @param passedBird true if the pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}