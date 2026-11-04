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
    
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** X-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values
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
     * Constructor initializes the pipe with specified parameters
     *
     * @param width      Width of the pipe
     * @param gap        Gap between top and bottom pipes
     * @param speed      Speed of pipe movement
     * @param xPosition  X-coordinate position of the pipe
     */
    public Pipe(int width, int gap, int speed, int xPosition) {
        this.width = width;
        this.gap = gap;
        this.speed = speed;
        this.xPosition = xPosition;
        this.topPipeHeight = calculateRandomTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
        this.passed = false;
    }
    
    /**
     * Generates a new pipe with random height
     */
    public void generate() {
        this.topPipeHeight = calculateRandomTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Moves the pipe by updating its x-position based on speed
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Calculates a random height for the top pipe
     *
     * @return Random height for the top pipe
     */
    private int calculateRandomTopPipeHeight() {
        // Generate a random height between 50 and 350
        return 50 + (int)(Math.random() * 300);
    }
    
    /**
     * Calculates the height of the bottom pipe based on the top pipe height
     *
     * @return Height of the bottom pipe
     */
    private int calculateBottomPipeHeight() {
        // Bottom pipe height is determined by screen height minus top pipe height minus gap
        // Assuming screen height is 500
        return 500 - this.topPipeHeight - this.gap;
    }
    
    /**
     * Gets the current width of the pipe
     *
     * @return Width of the pipe
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the current gap between pipes
     *
     * @return Gap between top and bottom pipes
     */
    public int getGap() {
        return this.gap;
    }
    
    /**
     * Gets the current speed of the pipe
     *
     * @return Speed of pipe movement
     */
    public int getSpeed() {
        return this.speed;
    }
    
    /**
     * Gets the current x-position of the pipe
     *
     * @return X-coordinate position of the pipe
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe
     *
     * @return Height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe
     *
     * @return Height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has passed the bird
     *
     * @return True if the pipe has passed the bird, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the pipe as passed
     */
    public void setPassed() {
        this.passed = true;
    }
}