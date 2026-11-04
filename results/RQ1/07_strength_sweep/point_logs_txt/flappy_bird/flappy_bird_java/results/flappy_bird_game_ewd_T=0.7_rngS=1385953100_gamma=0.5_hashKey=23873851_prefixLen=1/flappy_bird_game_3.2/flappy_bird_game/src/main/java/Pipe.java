/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Speed of the pipe movement */
    private final int speed;
    /** Top pipe height */
    private int topPipeHeight;
    /** Bottom pipe height */
    private int bottomPipeHeight;
    /** Flag indicating if pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default settings.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.speed = DEFAULT_SPEED;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe height accordingly.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 300)
        this.topPipeHeight = (int) (Math.random() * 250) + 50;
        // Calculate bottom pipe height based on gap and screen height
        this.bottomPipeHeight = 400 - topPipeHeight - gapSize;
        // Reset passed flag
        this.passedBird = false;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     *
     * @return true if pipe has passed the bird, false otherwise
     */
    public boolean hasPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     *
     * @param passedBird true if pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
    
    /**
     * Checks if the pipe is off-screen.
     *
     * @return true if pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
}