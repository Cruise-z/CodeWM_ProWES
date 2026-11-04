/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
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
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
        this.passed = false;
    }
    
    /**
     * Constructor to initialize the pipe with custom values.
     *
     * @param xPosition x position of the pipe
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeHeight height of the bottom pipe
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the pipe's x position based on its speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new pipe with random heights.
     * The gap size remains constant, but the top and bottom pipe heights are randomized.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 300)
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 400 - randomTopHeight - GAP_SIZE;
        this.xPosition = DEFAULT_X_POSITION;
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
        return PIPE_WIDTH;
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
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}