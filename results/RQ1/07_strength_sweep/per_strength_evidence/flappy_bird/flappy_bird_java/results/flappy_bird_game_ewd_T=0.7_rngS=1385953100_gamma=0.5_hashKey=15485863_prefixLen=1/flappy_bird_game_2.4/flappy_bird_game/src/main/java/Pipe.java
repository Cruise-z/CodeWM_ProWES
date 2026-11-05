/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate a new pipe with random heights.
     * The gap position is randomly determined within valid bounds.
     */
    public void generate() {
        // Reset the passed flag for a new pipe
        passed = false;
        
        // Randomly determine the top pipe height
        // The bottom pipe height will be determined by the remaining space
        int maxTopHeight = 300; // Maximum height for top pipe
        int minTopHeight = 50;  // Minimum height for top pipe
        
        // Generate random top pipe height within constraints
        this.topPipeHeight = (int) (Math.random() * (maxTopHeight - minTopHeight) + minTopHeight);
        
        // Calculate bottom pipe height based on the gap and top pipe height
        this.bottomPipeHeight = 400 - topPipeHeight - gapSize;
    }
    
    /**
     * Get the current x position of the pipe.
     * 
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the gap size between top and bottom pipes.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Get the height of the top pipe.
     * 
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Check if the pipe has passed the bird.
     * 
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Set the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}