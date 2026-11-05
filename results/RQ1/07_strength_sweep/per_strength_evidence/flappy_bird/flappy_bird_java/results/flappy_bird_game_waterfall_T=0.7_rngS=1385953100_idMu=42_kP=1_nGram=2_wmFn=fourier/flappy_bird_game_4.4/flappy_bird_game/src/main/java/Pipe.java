/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int pipeSpeed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Moves the pipe by updating its x position
     */
    public void move() {
        this.xPosition -= this.pipeSpeed;
    }
    
    /**
     * Generates a new pipe with random height values
     * 
     * @param screenHeight the height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate random height for top pipe (between 50 and screenHeight - gapSize - 50)
        this.topPipeHeight = 50 + (int)(Math.random() * (screenHeight - this.gapSize - 100));
        this.bottomPipeHeight = screenHeight - this.gapSize - this.topPipeHeight;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Gets the current x position of the pipe
     *
     * @return x position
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
     * Checks if the pipe has passed the bird
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the passed flag to indicate the bird has passed the pipe
     */
    public void setPassed() {
        this.passed = true;
    }
}