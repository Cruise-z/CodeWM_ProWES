/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Gap between top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Height of the pipe */
    private int pipeHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_PIPE_SPEED;
        this.pipeHeight = DEFAULT_PIPE_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.passed = false;
        this.topPipeY = 0;
        this.bottomPipeY = 0;
    }
    
    /**
     * Generates pipes with random height for the top pipe.
     * The bottom pipe is positioned to maintain the gap.
     * 
     * @param windowHeight The height of the game window
     */
    public void generate(int windowHeight) {
        // Generate a random height for the top pipe between 50 and (windowHeight - gapSize - 50)
        int topPipeHeight = 50 + (int)(Math.random() * (windowHeight - gapSize - 100));
        
        // Set positions for top and bottom pipes
        this.topPipeY = topPipeHeight;
        this.bottomPipeY = topPipeHeight + gapSize;
    }
    
    /**
     * Moves the pipe to the left by its speed.
     * This creates the illusion of the bird moving forward.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Gets the x position of the pipe.
     * 
     * @return The x coordinate of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     * 
     * @return The y coordinate of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     * 
     * @return The y coordinate of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the gap size between the pipes.
     * 
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the pipe height.
     * 
     * @return The pipe height
     */
    public int getPipeHeight() {
        return pipeHeight;
    }
    
    /**
     * Gets the pipe width.
     * 
     * @return The pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     * 
     * @return True if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe.
     * 
     * @param passed The new value for the passed flag
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}