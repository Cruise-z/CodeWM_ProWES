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
    
    /** Whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize a pipe at default position.
     */
    public Pipe() {
        this.x = 400;
        this.topHeight = generateRandomTopHeight();
        this.bottomHeight = 400 - this.topHeight - DEFAULT_GAP;
        this.passed = false;
    }
    
    /**
     * Constructor to initialize a pipe at specified position.
     *
     * @param x Initial x position
     * @param topHeight Height of the top pipe
     * @param bottomHeight Height of the bottom pipe
     */
    public Pipe(int x, int topHeight, int bottomHeight) {
        this.x = x;
        this.topHeight = topHeight;
        this.bottomHeight = bottomHeight;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left by the pipe speed.
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Generates a new pipe at the right edge of the screen.
     * 
     * @return A new Pipe object positioned at the right edge
     */
    public static Pipe generate() {
        Pipe pipe = new Pipe();
        pipe.x = 400;
        pipe.topHeight = pipe.generateRandomTopHeight();
        pipe.bottomHeight = 400 - pipe.topHeight - DEFAULT_GAP;
        pipe.passed = false;
        return pipe;
    }
    
    /**
     * Generates a random height for the top pipe.
     * 
     * @return Random height for the top pipe
     */
    private int generateRandomTopHeight() {
        // Generate a random height between 50 and 300
        return 50 + (int)(Math.random() * 250);
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomHeight() {
        return bottomHeight;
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
     * Sets the passed status of the pipe.
     *
     * @param passed New passed status
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}