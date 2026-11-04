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
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Constructor to initialize the pipe with custom values.
     *
     * @param xPosition x coordinate of the pipe
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeHeight height of the bottom pipe
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left, simulating the scrolling effect.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new pipe with random heights.
     * The gap size remains constant while the pipe heights are randomized.
     */
    public void generate() {
        // Generate random heights for top and bottom pipes
        // Ensure that both pipes fit within the screen and maintain the gap
        int maxHeight = 300; // Maximum possible height for top pipe
        int minHeight = 50;  // Minimum possible height for top pipe
        
        // Randomly select top pipe height
        this.topPipeHeight = (int) (Math.random() * (maxHeight - minHeight + 1)) + minHeight;
        
        // Calculate bottom pipe height based on the gap and total screen height
        this.bottomPipeHeight = 400 - this.topPipeHeight - GAP_SIZE;
        
        // Reset x position to the right edge
        this.xPosition = 400;
        
        // Reset passed flag
        this.passed = false;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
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
     * @param passed the new passed status
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}