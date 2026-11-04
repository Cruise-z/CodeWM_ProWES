/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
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
    /** Height of the screen */
    private static final int SCREEN_HEIGHT = 600;
    /** Minimum height for pipe generation */
    private static final int MIN_PIPE_HEIGHT = 50;

    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private int gapSize;
    /** Speed of the pipe movement */
    private int speed;

    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
        generate();
    }

    /**
     * Generates new pipe heights for top and bottom pipes.
     * The gap remains constant while the pipe heights are randomly determined
     * within valid bounds to ensure the bird can pass through.
     */
    public void generate() {
        // Generate a random height for the top pipe
        // Ensure there's enough space for the gap and that pipes don't go off-screen
        int maxTopHeight = SCREEN_HEIGHT - gapSize - MIN_PIPE_HEIGHT;
        this.topPipeHeight = (int) (Math.random() * maxTopHeight) + MIN_PIPE_HEIGHT;
        this.bottomPipeHeight = SCREEN_HEIGHT - topPipeHeight - gapSize;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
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
     * Gets the gap size between the top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the speed of the pipe movement.
     *
     * @return the speed
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the pipe movement.
     *
     * @param speed the new speed
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }
}