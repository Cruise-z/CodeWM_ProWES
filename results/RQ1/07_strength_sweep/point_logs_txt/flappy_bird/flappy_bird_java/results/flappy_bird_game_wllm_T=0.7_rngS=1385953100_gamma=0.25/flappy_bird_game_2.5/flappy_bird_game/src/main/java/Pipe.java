/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move from right to left */
    private static final int DEFAULT_MOVEMENT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x-coordinate position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Movement speed of the pipe */
    private int movementSpeed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;

    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.movementSpeed = DEFAULT_MOVEMENT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
    }

    /**
     * Move the pipe to the left by the movement speed.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= movementSpeed;
    }

    /**
     * Generate a new pipe with random height for the gap.
     * This method creates a new pipe configuration.
     */
    public void generate() {
        // Reset x position to the right side of the screen
        xPosition = 400;
        
        // Generate a random height for the top pipe
        // The bottom pipe will fill the rest of the space
        int maxHeight = 300; // Maximum height for top pipe
        int minHeight = 50;  // Minimum height for top pipe
        
        // Random height between min and max for top pipe
        topPipeHeight = minHeight + (int)(Math.random() * (maxHeight - minHeight));
        
        // Calculate bottom pipe height to maintain gap
        bottomPipeHeight = 400 - topPipeHeight - gapSize;
    }

    /**
     * Get the current x-coordinate position of the pipe.
     *
     * @return x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the gap size between the top and bottom pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Get the movement speed of the pipe.
     *
     * @return movement speed
     */
    public int getMovementSpeed() {
        return movementSpeed;
    }

    /**
     * Get the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Get the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Set the x-coordinate position of the pipe.
     *
     * @param xPosition new x-coordinate position
     */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Set the gap size between the top and bottom pipes.
     *
     * @param gapSize new gap size
     */
    public void setGapSize(int gapSize) {
        this.gapSize = gapSize;
    }

    /**
     * Set the movement speed of the pipe.
     *
     * @param movementSpeed new movement speed
     */
    public void setMovementSpeed(int movementSpeed) {
        this.movementSpeed = movementSpeed;
    }

    /**
     * Set the height of the top pipe.
     *
     * @param topPipeHeight new top pipe height
     */
    public void setTopPipeHeight(int topPipeHeight) {
        this.topPipeHeight = topPipeHeight;
    }

    /**
     * Set the height of the bottom pipe.
     *
     * @param bottomPipeHeight new bottom pipe height
     */
    public void setBottomPipeHeight(int bottomPipeHeight) {
        this.bottomPipeHeight = bottomPipeHeight;
    }
}