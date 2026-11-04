/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 300;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 300;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = 800;  // Start off-screen to the right
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.speed = PIPE_SPEED;
        this.passed = false;
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     * 
     * @param xPosition X position of the pipe
     * @param topPipeHeight Height of the top pipe
     * @param bottomPipeHeight Height of the bottom pipe
     * @param gap Gap between the pipes
     * @param speed Speed of the pipe movement
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight, int gap, int speed) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.gap = gap;
        this.speed = speed;
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate a new pipe with random height for the gap.
     * This method sets the heights of both pipes randomly while maintaining the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 400
        int randomTopHeight = 50 + (int)(Math.random() * 350);
        
        // Calculate bottom pipe height to maintain the gap
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 600 - randomTopHeight - gap;
        
        // Reset x position to the right edge
        this.xPosition = 800;
        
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
     * Get the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the gap between the pipes.
     *
     * @return gap between the pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Get the speed of the pipe movement.
     *
     * @return speed of the pipe movement
     */
    public int getSpeed() {
        return speed;
    }
    
    /**
     * Check if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Set the passed flag.
     *
     * @param passed the new value for the passed flag
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}