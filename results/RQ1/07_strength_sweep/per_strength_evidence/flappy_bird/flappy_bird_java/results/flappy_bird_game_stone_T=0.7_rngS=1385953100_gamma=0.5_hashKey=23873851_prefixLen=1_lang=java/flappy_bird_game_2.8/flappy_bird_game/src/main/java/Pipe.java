/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, positioning, and movement logic.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    /** Default pipe speed */
    private static final int PIPE_SPEED = 3;
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;

    /** X position of the pipe */
    private int x;
    /** Gap size between top and bottom pipes */
    private int gapSize;
    /** Width of the pipe */
    private int width;
    /** Speed of the pipe movement */
    private int speed;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;

    /**
     * Constructor for Pipe.
     * Initializes the pipe at default position with default properties.
     */
    public Pipe() {
        this.x = DEFAULT_X_POSITION;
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
        x -= speed;
    }

    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap size and screen height.
     *
     * @param screenHeight The height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random height for the top pipe (between 50 and screenHeight - gapSize - 50)
        this.topPipeHeight = 50 + (int)(Math.random() * (screenHeight - this.gapSize - 100));
        this.bottomPipeHeight = screenHeight - this.gapSize - this.topPipeHeight;
    }

    /**
     * Gets the current x position of the pipe.
     *
     * @return The x position
     */
    public int getX() {
        return x;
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
    public int getWidth() {
        return width;
    }

    /**
     * Gets the speed of the pipe movement.
     *
     * @return The pipe speed
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return The top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return The bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth The width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + width < 0;
    }
}