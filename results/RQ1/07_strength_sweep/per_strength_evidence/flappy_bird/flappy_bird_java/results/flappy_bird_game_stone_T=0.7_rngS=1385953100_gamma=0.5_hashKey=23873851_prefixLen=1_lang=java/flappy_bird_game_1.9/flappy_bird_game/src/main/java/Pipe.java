/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, positioning, and movement logic.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Minimum y position for top pipe */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    /** Maximum y position for top pipe */
    private static final int MAX_TOP_PIPE_HEIGHT = 350;

    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Gap between top and bottom pipes */
    private int gapSize;
    /** Width of the pipe */
    private int pipeWidth;
    /** Speed at which the pipe moves */
    private int speed;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with random top pipe height.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeWidth = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.topPipeHeight = (int) (Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT) + MIN_TOP_PIPE_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it to the left.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generates a new pipe with a random top pipe height.
     * This method resets the pipe's position and generates a new random height.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = (int) (Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT) + MIN_TOP_PIPE_HEIGHT);
    }

    /**
     * Gets the current x position of the pipe.
     *
     * @return The x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return The pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }

    /**
     * Gets the y position of the bottom pipe.
     * The bottom pipe starts below the gap.
     *
     * @return The y position of the bottom pipe
     */
    public int getBottomPipeYPosition() {
        return topPipeHeight + gapSize;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return 400 - topPipeHeight - gapSize;
    }
}