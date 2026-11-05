/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipe */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;

    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the top and bottom pipe */
    private int gapSize;
    /** Speed at which the pipe moves */
    private int speed;

    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
    }

    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition the initial x position of the pipe
     * @param topPipeHeight the height of the top pipe
     * @param bottomPipeHeight the height of the bottom pipe
     * @param gapSize the gap between the top and bottom pipe
     * @param speed the speed at which the pipe moves
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight, int gapSize, int speed) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.gapSize = gapSize;
        this.speed = speed;
    }

    /**
     * Updates the pipe's position by moving it to the left.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generates a new random pipe with a random top pipe height.
     * The bottom pipe height is calculated based on the gap size and screen height.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        // Calculate bottom pipe height based on the gap size and screen height
        this.bottomPipeHeight = 400 - this.topPipeHeight - this.gapSize;
        // Reset x position to the right side of the screen
        this.xPosition = 400;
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
     * Gets the gap size between the top and bottom pipe.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the speed of the pipe.
     *
     * @return the speed
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}