/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** X coordinate of the pipe */
    private int x;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe at default position.
     */
    public Pipe() {
        this.x = DEFAULT_X_POSITION;
        this.passed = false;
        generate();
    }
    
    /**
     * Constructor to initialize the pipe at specified x position.
     *
     * @param x Initial x coordinate
     */
    public Pipe(int x) {
        this.x = x;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates random heights for the top and bottom pipes.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 400 - this.topPipeHeight - GAP_SIZE;
    }
    
    /**
     * Moves the pipe to the left by the pipe speed.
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
     * Gets the current x coordinate of the pipe.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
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
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap size between the pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return GAP_SIZE;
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
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        passed = true;
    }
}