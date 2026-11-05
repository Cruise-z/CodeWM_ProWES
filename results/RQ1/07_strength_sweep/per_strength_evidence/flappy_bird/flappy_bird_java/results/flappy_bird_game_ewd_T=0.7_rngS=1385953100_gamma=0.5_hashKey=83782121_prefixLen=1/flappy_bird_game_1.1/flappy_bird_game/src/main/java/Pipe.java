/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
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
    
    /** Whether the pipe has been passed by the bird */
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
     * Constructor to initialize the pipe at specified position.
     *
     * @param x initial x position
     */
    public Pipe(int x) {
        this.x = x;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates random pipe heights for top and bottom pipes.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int topHeight = 50 + (int)(Math.random() * 250);
        this.topPipeHeight = topHeight;
        this.bottomPipeHeight = 400 - topHeight - PIPE_GAP;
    }
    
    /**
     * Moves the pipe to the left.
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Gets the x coordinate of the pipe.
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
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}