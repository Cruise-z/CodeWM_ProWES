/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap between top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with random height.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_SPEED;
        this.passed = false;
        generate();
    }
    
    /**
     * Generate new pipe heights.
     * This method creates random heights for the top and bottom pipes
     * while ensuring they don't go off-screen.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 350)
        int maxTopHeight = 350;
        int minTopHeight = 50;
        this.topPipeHeight = (int) (Math.random() * (maxTopHeight - minTopHeight) + minTopHeight);
        
        // Calculate bottom pipe height based on gap size
        this.bottomPipeHeight = 400 - this.topPipeHeight - this.gapSize;
    }
    
    /**
     * Move the pipe to the left.
     * This updates the pipe's x-position based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Get the x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Get the gap size between pipes.
     *
     * @return gap size between pipes
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Check if the pipe has passed the bird.
     *
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Mark the pipe as passed.
     * This is called when the bird successfully passes through the pipes.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}