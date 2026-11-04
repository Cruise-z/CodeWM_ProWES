/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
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
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    /** Speed at which pipes move */
    private final int pipeSpeed;
    /** Height of the pipe */
    private final int pipeHeight;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Top pipe y position */
    private int topPipeY;
    /** Bottom pipe y position */
    private int bottomPipeY;
    /** Top pipe height */
    private int topPipeHeight;
    /** Bottom pipe height */
    private int bottomPipeHeight;
    /** Flag indicating if pipe has passed the bird */
    private boolean passedBird;

    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_PIPE_SPEED, DEFAULT_PIPE_HEIGHT, DEFAULT_PIPE_WIDTH);
    }

    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition initial x position
     * @param gapSize gap size between top and bottom pipes
     * @param pipeSpeed speed at which pipes move
     * @param pipeHeight height of the pipe
     * @param pipeWidth width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int pipeSpeed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.pipeSpeed = pipeSpeed;
        this.pipeHeight = pipeHeight;
        this.pipeWidth = pipeWidth;
        this.passedBird = false;
        this.topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize)) + 1;
        this.bottomPipeHeight = pipeHeight - this.topPipeHeight - gapSize;
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + gapSize;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }

    /**
     * Generates a new pipe with random height.
     * Resets the pipe position and generates a new random height for the top pipe.
     */
    public void generate() {
        this.xPosition = 400;
        this.topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize)) + 1;
        this.bottomPipeHeight = pipeHeight - this.topPipeHeight - gapSize;
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + gapSize;
        this.passedBird = false;
    }

    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the top pipe y position.
     *
     * @return top pipe y position
     */
    public int getTopPipeY() {
        return topPipeY;
    }

    /**
     * Gets the bottom pipe y position.
     *
     * @return bottom pipe y position
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }

    /**
     * Gets the top pipe height.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the bottom pipe height.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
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
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }

    /**
     * Sets the passedBird flag.
     *
     * @param passedBird true if pipe has been passed, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}