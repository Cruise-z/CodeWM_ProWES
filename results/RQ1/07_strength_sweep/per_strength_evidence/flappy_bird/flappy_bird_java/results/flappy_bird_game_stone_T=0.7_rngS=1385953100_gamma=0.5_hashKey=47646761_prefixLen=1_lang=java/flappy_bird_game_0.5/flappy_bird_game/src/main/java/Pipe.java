/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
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
    
    /** Whether the pipe has been passed by the bird */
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
     * Generates new pipe positions with a random height for the top pipe.
     * The bottom pipe is positioned accordingly with the fixed gap.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int topPipeHeight = 50 + (int)(Math.random() * 350);
        
        // Set positions for top and bottom pipes
        this.topPipeY = topPipeHeight - PIPE_HEIGHT; // Top pipe starts above the screen
        this.bottomPipeY = topPipeHeight + gap; // Bottom pipe starts below the top pipe
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return the top pipe y position
     */
    public int getTopPipeY() {
        return this.topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return the bottom pipe y position
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the height of the pipe.
     *
     * @return the pipe height
     */
    public int getHeight() {
        return PIPE_HEIGHT;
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
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}