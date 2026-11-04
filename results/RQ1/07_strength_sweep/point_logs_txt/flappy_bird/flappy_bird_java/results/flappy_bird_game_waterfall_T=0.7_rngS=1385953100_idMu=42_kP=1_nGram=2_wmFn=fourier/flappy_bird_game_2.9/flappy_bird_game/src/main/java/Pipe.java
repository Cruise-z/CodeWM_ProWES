/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeYPosition;
    
    /** Y position of the bottom pipe */
    private int bottomPipeYPosition;
    
    /** Flag indicating whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeYPosition = 0;
        this.bottomPipeYPosition = this.topPipeHeight + this.gap;
        this.passed = false;
    }
    
    /**
     * Moves the pipe leftward based on its speed
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe
     * The bottom pipe height is automatically calculated based on the gap
     */
    public void generate() {
        // Generate random height for top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 500 - this.topPipeHeight - this.gap;
        this.xPosition = 400;
        this.topPipeYPosition = 0;
        this.bottomPipeYPosition = this.topPipeHeight + this.gap;
        this.passed = false;
    }
    
    /**
     * Gets the width of the pipe
     *
     * @return width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the gap between top and bottom pipes
     *
     * @return gap
     */
    public int getGap() {
        return this.gap;
    }
    
    /**
     * Gets the speed of the pipe movement
     *
     * @return speed
     */
    public int getSpeed() {
        return this.speed;
    }
    
    /**
     * Gets the height of the top pipe
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the x position of the pipe
     *
     * @return x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the y position of the top pipe
     *
     * @return top pipe y position
     */
    public int getTopPipeYPosition() {
        return this.topPipeYPosition;
    }
    
    /**
     * Gets the y position of the bottom pipe
     *
     * @return bottom pipe y position
     */
    public int getBottomPipeYPosition() {
        return this.bottomPipeYPosition;
    }
    
    /**
     * Checks if the pipe has passed the bird
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe
     */
    public void setPassed() {
        this.passed = true;
    }
}