/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_MOVEMENT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** X-coordinate position of the pipe */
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
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.movementSpeed = DEFAULT_MOVEMENT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
    }

    /**
     * Move the pipe horizontally to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= movementSpeed;
    }

    /**
     * Generate a new pipe with random height values.
     * This creates a new pipe configuration for the game.
     */
    public void generate() {
        // Reset to default position
        xPosition = DEFAULT_X_POSITION;
        
        // Generate random heights for top and bottom pipes
        // Ensure there's enough space for the bird to pass through
        topPipeHeight = (int) (Math.random() * 200) + 50;
        bottomPipeHeight = 400 - topPipeHeight - gapSize;
    }

    /**
     * Get the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the gap size between the top and bottom pipes.
     *
     * @return The gap size between pipes
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Get the movement speed of the pipe.
     *
     * @return The movement speed of the pipe
     */
    public int getMovementSpeed() {
        return movementSpeed;
    }

    /**
     * Get the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Get the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Set the x-coordinate position of the pipe.
     *
     * @param xPosition The new x-coordinate position
     */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Set the gap size between the top and bottom pipes.
     *
     * @param gapSize The new gap size
     */
    public void setGapSize(int gapSize) {
        this.gapSize = gapSize;
    }

    /**
     * Set the movement speed of the pipe.
     *
     * @param movementSpeed The new movement speed
     */
    public void setMovementSpeed(int movementSpeed) {
        this.movementSpeed = movementSpeed;
    }

    /**
     * Set the height of the top pipe.
     *
     * @param topPipeHeight The new height of the top pipe
     */
    public void setTopPipeHeight(int topPipeHeight) {
        this.topPipeHeight = topPipeHeight;
    }

    /**
     * Set the height of the bottom pipe.
     *
     * @param bottomPipeHeight The new height of the bottom pipe
     */
    public void setBottomPipeHeight(int bottomPipeHeight) {
        this.bottomPipeHeight = bottomPipeHeight;
    }
}