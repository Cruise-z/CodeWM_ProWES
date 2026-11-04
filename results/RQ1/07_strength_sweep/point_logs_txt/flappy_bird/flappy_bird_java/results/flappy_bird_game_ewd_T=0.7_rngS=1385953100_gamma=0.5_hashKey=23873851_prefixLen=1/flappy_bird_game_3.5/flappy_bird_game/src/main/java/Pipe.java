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
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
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
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return pipeWidth;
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
     * Sets the passed flag for the pipe.
     *
     * @param passed new value for the passed flag
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
    
    /**
     * Checks if the pipe is off-screen (to the left of the screen).
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
}