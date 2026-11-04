/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, positioning, and movement logic.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;

    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipes */
    private int gapSize;
    /** Width of the pipe */
    private int width;
    /** Speed at which the pipe moves */
    private int speed;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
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
     * Generates a new pipe with random height for the gap.
     * This method can be used to create new pipes when needed.
     */
    public void generate() {
        // Reset to default position
        xPosition = DEFAULT_X_POSITION;
        
        // Generate random height for the top pipe (between 50 and 300)
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate bottom pipe height based on gap size
        topPipeHeight = randomTopHeight;
        bottomPipeHeight = 400 - randomTopHeight - gapSize;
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
     * @return The width of the pipe
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the speed of the pipe.
     *
     * @return The speed of the pipe
     */
    public int getSpeed() {
        return speed;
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
}