/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipe */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap position of the pipe (top pipe bottom y-coordinate) */
    private int gapPosition;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapPosition = 200; // Default gap position
        this.topPipeHeight = gapPosition;
        this.bottomPipeHeight = 600 - gapPosition - DEFAULT_GAP_SIZE;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generate a new pipe with random gap position
     */
    public void generate() {
        // Reset position to the right side of the screen
        this.xPosition = 400;
        
        // Generate a random gap position between 100 and 500
        this.gapPosition = 100 + (int)(Math.random() * 400);
        
        // Calculate pipe heights
        this.topPipeHeight = gapPosition;
        this.bottomPipeHeight = 600 - gapPosition - DEFAULT_GAP_SIZE;
        
        // Reset passed flag
        this.passed = false;
    }
    
    /**
     * Get the current x position of the pipe
     * 
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the gap position of the pipe
     * 
     * @return gap position
     */
    public int getGapPosition() {
        return gapPosition;
    }
    
    /**
     * Get the top pipe height
     * 
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the bottom pipe height
     * 
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get whether the pipe has been passed
     * 
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Set the passed flag
     * 
     * @param passed the passed flag value
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}