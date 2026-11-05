/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed at which pipes move */
    private int speed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Constructor to initialize the pipe with custom values.
     *
     * @param xPosition x position of the pipe
     * @param gapSize gap size between pipes
     * @param speed speed of the pipe movement
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeHeight height of the bottom pipe
     */
    public Pipe(int xPosition, int gapSize, int speed, int topPipeHeight, int bottomPipeHeight) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.speed = speed;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left based on its speed.
     * Updates the pipe's x position.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random heights.
     * The top pipe height is randomly generated while maintaining the gap.
     */
    public void generate() {
        // Generate a random top pipe height between 50 and 300
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate the bottom pipe height based on the gap and screen height
        int screenHeight = 500; // Assuming a fixed screen height
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = screenHeight - randomTopHeight - gapSize;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe has moved off the screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + 50 < 0; // Assuming pipe width is 50 pixels
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return the x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed of the pipe movement.
     *
     * @return the speed
     */
    public int getSpeed() {
        return speed;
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