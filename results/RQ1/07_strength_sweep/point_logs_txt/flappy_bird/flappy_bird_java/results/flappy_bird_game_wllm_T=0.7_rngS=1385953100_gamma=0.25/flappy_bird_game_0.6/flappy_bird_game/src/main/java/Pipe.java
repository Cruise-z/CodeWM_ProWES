/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default x position where pipes start */
    private static final int PIPE_START_X = 400;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = PIPE_START_X;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left by the pipe speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generate a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap.
     */
    public void generate() {
        // Reset pipe position to the right edge
        this.xPosition = PIPE_START_X;
        
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        
        // Reset passed flag
        this.passed = false;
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
     * Get the gap between top and bottom pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Check if the pipe has been passed by the bird.
     *
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Mark the pipe as passed.
     */
    public void setPassed() {
        this.passed = true;
    }
}