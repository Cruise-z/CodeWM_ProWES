/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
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
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between top and bottom pipes */
    private final int gapSize;
    
    /** Speed of the pipe movement */
    private final int pipeSpeed;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Height of the pipe */
    private final int pipeHeight;
    
    /** Flag indicating if the pipe has been passed */
    private boolean passed;

    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_PIPE_SPEED, DEFAULT_PIPE_HEIGHT, DEFAULT_PIPE_WIDTH);
    }

    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition x position of the pipe
     * @param gapSize gap size between top and bottom pipes
     * @param pipeSpeed speed of the pipe movement
     * @param pipeHeight height of the pipe
     * @param pipeWidth width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int pipeSpeed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.pipeSpeed = pipeSpeed;
        this.pipeHeight = pipeHeight;
        this.pipeWidth = pipeWidth;
        this.passed = false;
        this.topPipeHeight = (int)(Math.random() * (pipeHeight - gapSize)) + 1;
        this.bottomPipeHeight = pipeHeight - this.topPipeHeight - gapSize;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }

    /**
     * Generates a new pipe with random height for the next pipe.
     */
    public void generate() {
        this.topPipeHeight = (int)(Math.random() * (pipeHeight - gapSize)) + 1;
        this.bottomPipeHeight = pipeHeight - this.topPipeHeight - gapSize;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }

    /**
     * Gets the x position of the pipe.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the pipe speed.
     *
     * @return pipe speed
     */
    public int getPipeSpeed() {
        return pipeSpeed;
    }

    /**
     * Gets the pipe width.
     *
     * @return pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }

    /**
     * Checks if the pipe has been passed.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Sets the passed flag.
     *
     * @param passed true if passed, false otherwise
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}