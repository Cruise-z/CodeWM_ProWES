/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Speed at which pipes move */
    private final int speed;
    /** Top pipe height */
    private int topPipeHeight;
    /** Bottom pipe height */
    private int bottomPipeHeight;
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.speed = DEFAULT_SPEED;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap size.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        this.topPipeHeight = (int) (Math.random() * 250) + 50;
        this.bottomPipeHeight = 400 - this.topPipeHeight - this.gapSize;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left based on the defined speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return y position of the top pipe
     */
    public int getTopPipeYPosition() {
        return 0;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return y position of the bottom pipe
     */
    public int getBottomPipeYPosition() {
        return topPipeHeight + gapSize;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed the pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}