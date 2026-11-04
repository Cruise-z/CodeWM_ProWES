/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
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
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    
    /** Speed of the pipe movement */
    private final int pipeSpeed;
    
    /** Height of the pipe */
    private final int pipeHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Flag indicating if the pipe has been passed by the bird */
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
        initializePipePositions();
    }

    /**
     * Initializes the positions of the top and bottom pipes.
     */
    private void initializePipePositions() {
        // Randomize the position of the gap
        int gapY = (int)(Math.random() * (400 - gapSize - 100)) + 50;
        this.topPipeY = gapY;
        this.bottomPipeY = gapY + gapSize;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }

    /**
     * Generates a new pipe with random gap position.
     */
    public void generate() {
        initializePipePositions();
        xPosition = 400;
        passed = false;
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
     * Gets the y position of the top pipe.
     *
     * @return top pipe y position
     */
    public int getTopPipeY() {
        return topPipeY;
    }

    /**
     * Gets the y position of the bottom pipe.
     *
     * @return bottom pipe y position
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }

    /**
     * Gets the height of the pipe.
     *
     * @return pipe height
     */
    public int getPipeHeight() {
        return pipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }

    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Sets the passed flag for the pipe.
     *
     * @param passed new passed status
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}