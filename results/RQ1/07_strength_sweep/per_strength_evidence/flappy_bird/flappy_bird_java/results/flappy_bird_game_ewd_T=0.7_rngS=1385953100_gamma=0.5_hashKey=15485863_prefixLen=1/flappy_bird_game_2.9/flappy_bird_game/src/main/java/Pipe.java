/**
 * Represents a pipe obstacle in the Flappy Bird game.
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
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructs a new Pipe with default values.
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
     * Constructs a new Pipe with specified parameters.
     *
     * @param xPosition x position of the pipe
     * @param gapSize gap size between pipes
     * @param speed speed of pipe movement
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
     * Updates the pipe's position by moving it left.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random heights while maintaining the gap.
     * 
     * @param pipeWidth width of the pipe
     * @param windowHeight height of the game window
     */
    public void generate(int pipeWidth, int windowHeight) {
        // Generate random top pipe height between 50 and (windowHeight - gapSize - 50)
        int maxTopHeight = windowHeight - gapSize - 50;
        this.topPipeHeight = 50 + (int)(Math.random() * (maxTopHeight - 50));
        this.bottomPipeHeight = windowHeight - topPipeHeight - gapSize;
        this.xPosition = 400;  // Reset to starting position
        this.passed = false;   // Reset pass flag
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     * 
     * @param screenWidth width of the screen
     * @return true if pipe is off screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return xPosition + 50 < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     * 
     * @param birdXPosition x position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean hasPassed(int birdXPosition) {
        return !passed && birdXPosition > xPosition;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        passed = true;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed of the pipe.
     *
     * @return speed
     */
    public int getSpeed() {
        return speed;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the flag indicating if pipe has been passed.
     *
     * @return passed flag
     */
    public boolean isPassed() {
        return passed;
    }
}