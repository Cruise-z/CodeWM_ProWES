/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 60;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;

    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Width of the pipe */
    private int width;
    /** Speed of the pipe movement */
    private int speed;
    /** Gap between top and bottom pipes */
    private int gap;

    /**
     * Constructor initializes a pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.width = DEFAULT_WIDTH;
        this.speed = DEFAULT_SPEED;
        this.gap = DEFAULT_GAP;
        this.topPipeHeight = (int) (Math.random() * (DEFAULT_PIPE_HEIGHT - gap)) + 50;
        this.bottomPipeHeight = DEFAULT_PIPE_HEIGHT - this.topPipeHeight - gap;
    }

    /**
     * Moves the pipe to the left based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap.
     */
    public void generate() {
        this.topPipeHeight = (int) (Math.random() * (DEFAULT_PIPE_HEIGHT - gap)) + 50;
        this.bottomPipeHeight = DEFAULT_PIPE_HEIGHT - this.topPipeHeight - gap;
        this.xPosition = DEFAULT_X_POSITION;
    }

    /**
     * Gets the x position of the pipe.
     *
     * @return The x coordinate of the pipe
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
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return width;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
}