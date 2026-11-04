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
     * Generates pipes at a random height with a fixed gap.
     */
    public Pipe() {
        this.xPosition = 800; // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe position accordingly.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int topPipeHeight = 50 + (int)(Math.random() * 350);
        
        // Set the y positions of the pipes
        this.topPipeY = topPipeHeight - PIPE_HEIGHT; // Top pipe starts above the screen
        this.bottomPipeY = topPipeHeight + gap; // Bottom pipe starts below the top pipe
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe has moved off the left side of the screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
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
     * Gets the gap between the top and bottom pipes.
     *
     * @return The gap between the pipes
     */
    public int getGap() {
        return gap;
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