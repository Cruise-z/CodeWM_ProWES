/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe with default values.
     * Generates a new pipe with random height for the top pipe.
     */
    public Pipe() {
        this.xPosition = 800; // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates a new pipe with a random height for the top pipe.
     * The bottom pipe is positioned accordingly to maintain the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int topPipeHeight = 50 + (int)(Math.random() * 350);
        
        // Set positions
        this.topPipeY = topPipeHeight - PIPE_HEIGHT; // Top pipe starts above the screen
        this.bottomPipeY = topPipeHeight + gap; // Bottom pipe starts below the top pipe
    }
    
    /**
     * Moves the pipe to the left by its speed.
     * Updates the x position of the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return The x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return The y position of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return The y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the height of the pipe.
     *
     * @return The height of the pipe
     */
    public int getHeight() {
        return PIPE_HEIGHT;
    }
    
    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return The gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     *
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     *
     * @param passed The flag value
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
    
    /**
     * Checks if the pipe is off-screen (to the left).
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}