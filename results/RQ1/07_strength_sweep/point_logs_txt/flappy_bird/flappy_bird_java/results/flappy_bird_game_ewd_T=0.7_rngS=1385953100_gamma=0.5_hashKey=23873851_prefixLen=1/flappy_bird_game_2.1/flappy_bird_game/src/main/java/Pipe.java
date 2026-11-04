/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation and movement.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** X position of the pipe */
    private double xPosition;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Width of the pipe */
    private int width;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gap = DEFAULT_GAP;
        this.width = DEFAULT_WIDTH;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }

    /**
     * Moves the pipe to the left.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Reset pipe position to the right edge
        xPosition = DEFAULT_X_POSITION;
        
        // Generate random height for the top pipe (between 50 and 300)
        topPipeHeight = (int) (Math.random() * 250) + 50;
        
        // Calculate bottom pipe height based on gap and screen height (400)
        bottomPipeHeight = 400 - topPipeHeight - gap;
        
        // Reset passed flag
        passed = false;
    }

    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return gap
     */
    public int getGap() {
        return gap;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the speed of the pipe movement.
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
     * Checks if the pipe has passed the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Sets the passed flag.
     *
     * @param passed new value for passed flag
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}