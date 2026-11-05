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
    
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Horizontal speed of the pipe */
    private int speed;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * Updates the pipe's x position based on its speed.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // In a real implementation, we would generate a random height
        // For now, we'll keep the default heights
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Gets the current width of the pipe.
     *
     * @return width of the pipe
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the current gap between pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return this.gap;
    }
    
    /**
     * Gets the current horizontal speed of the pipe.
     *
     * @return speed of the pipe
     */
    public int getSpeed() {
        return this.speed;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}