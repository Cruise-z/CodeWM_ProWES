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
    
    /** Gap position of the pipe (y-coordinate of top pipe) */
    private int gapPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapPosition = 150;
        this.topPipeHeight = 0;
        this.bottomPipeHeight = 0;
        this.passed = false;
        generate();
    }
    
    /**
     * Generate new pipe with random gap position
     */
    public void generate() {
        // Generate a random gap position between 50 and 400
        this.gapPosition = 50 + (int)(Math.random() * 350);
        this.topPipeHeight = this.gapPosition;
        this.bottomPipeHeight = 600 - this.gapPosition - DEFAULT_GAP_SIZE;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left
     */
    public void move() {
        xPosition -= PIPE_SPEED;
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
     * Get the height of the top pipe
     * 
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe
     * 
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Check if the pipe has been passed by the bird
     * 
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Mark the pipe as passed
     */
    public void markAsPassed() {
        this.passed = true;
    }
    
    /**
     * Check if the pipe is off-screen
     * 
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}