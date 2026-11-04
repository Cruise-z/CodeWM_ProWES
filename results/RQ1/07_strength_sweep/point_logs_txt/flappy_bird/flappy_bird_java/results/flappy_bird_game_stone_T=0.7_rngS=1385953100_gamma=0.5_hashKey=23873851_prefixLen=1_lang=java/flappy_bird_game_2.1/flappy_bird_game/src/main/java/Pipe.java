/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, positioning, and movement logic.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Minimum y position for top pipe */
    private static final int MIN_TOP_PIPE_Y = 50;
    /** Maximum y position for top pipe */
    private static final int MAX_TOP_PIPE_Y = 350;

    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private int gapSize;
    /** Speed at which pipes move */
    private int speed;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with random height.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
        generate();
    }

    /**
     * Generates new pipe positions.
     * Creates a new random height for the top pipe and calculates the bottom pipe height.
     */
    public void generate() {
        // Generate a random height for the top pipe within valid range
        this.topPipeHeight = MIN_TOP_PIPE_Y + (int)(Math.random() * (MAX_TOP_PIPE_Y - MIN_TOP_PIPE_Y));
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = 500 - this.topPipeHeight - this.gapSize;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        // Move the pipe leftward by its speed
        xPosition -= speed;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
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
     * Gets the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the gap size between the top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the speed of the pipe movement.
     *
     * @return The pipe speed
     */
    public int getSpeed() {
        return speed;
    }
}