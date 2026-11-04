/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** X coordinate of the pipe */
    private int x;
    
    /** Height of the top pipe */
    private int topHeight;
    
    /** Height of the bottom pipe */
    private int bottomHeight;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize a pipe at default position.
     */
    public Pipe() {
        this.x = 800; // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.passed = false;
        generate();
    }
    
    /**
     * Constructor to initialize a pipe at specified position.
     *
     * @param x Initial x position
     */
    public Pipe(int x) {
        this.x = x;
        this.gap = DEFAULT_GAP;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates random heights for the top and bottom pipes.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        this.topHeight = 50 + (int)(Math.random() * 250);
        this.bottomHeight = 400 - this.topHeight - this.gap;
    }
    
    /**
     * Moves the pipe to the left.
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the x coordinate of the pipe.
     *
     * @return The x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return The top pipe height
     */
    public int getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return The bottom pipe height
     */
    public int getBottomHeight() {
        return bottomHeight;
    }
    
    /**
     * Gets the gap between the pipes.
     *
     * @return The gap size
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}