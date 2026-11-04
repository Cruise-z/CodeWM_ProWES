/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles pipe generation, movement, and position within the game world.
 */
public class Pipe {
    
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move leftward */
    private static final int PIPE_SPEED = 3;
    
    /** Current x-coordinate position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Width of the pipes */
    private int width;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Flag indicating whether pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.passed = false;
        this.topPipeHeight = calculateTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
    }
    
    /**
     * Generates a new pipe with random height
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
        this.topPipeHeight = calculateTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
    }
    
    /**
     * Moves the pipe by updating its x-position based on speed
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Calculates the height of the top pipe
     * 
     * @return calculated height of top pipe
     */
    private int calculateTopPipeHeight() {
        // Generate random height between 50 and 300
        return 50 + (int)(Math.random() * 250);
    }
    
    /**
     * Calculates the height of the bottom pipe based on top pipe height
     * 
     * @return calculated height of bottom pipe
     */
    private int calculateBottomPipeHeight() {
        // Bottom pipe height plus gap should not exceed screen height (400)
        // So bottom pipe height = 400 - top pipe height - gap size
        return 400 - this.topPipeHeight - this.gapSize;
    }
    
    /**
     * Checks if the bird has passed the pipe
     * 
     * @param birdXPosition x-position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean isPassed(int birdXPosition) {
        if (!this.passed && birdXPosition > this.xPosition + this.width) {
            this.passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current x-coordinate position of the pipe
     * 
     * @return x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the gap size between top and bottom pipes
     * 
     * @return gap size
     */
    public int getGapSize() {
        return this.gapSize;
    }
    
    /**
     * Gets the width of the pipes
     * 
     * @return pipe width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the top pipe
     * 
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe
     * 
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe is off-screen (moved completely to the left)
     * 
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + this.width < 0;
    }
}