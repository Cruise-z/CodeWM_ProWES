/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision properties.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Speed at which the pipe moves */
    private int pipeSpeed;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Flag indicating if the pipe has been passed */
    private boolean passed;

    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_PIPE_HEIGHT;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.passed = false;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to simulate continuous motion.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }

    /**
     * Generates a new pipe with random height for the top pipe,
     * and calculates the corresponding bottom pipe height.
     * The gap between pipes remains constant.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 250)
        int randomTopHeight = 50 + (int)(Math.random() * 200);
        
        // Calculate bottom pipe height based on gap and top pipe height
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 400 - randomTopHeight - gapSize;
        
        // Reset x position to the right side of the screen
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
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }

    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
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
     * Sets the passed flag to indicate the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}