/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 80;
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 500;
    /** Default x position where pipes start */
    private static final int PIPE_START_X = 600;
    
    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the top and bottom pipes */
    private final int gap;
    /** Speed at which the pipe moves */
    private final int speed;
    /** Width of the pipe */
    private final int width;
    /** Height of the pipe */
    private final int height;
    /** Flag indicating if the pipe has been passed */
    private boolean passed;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this(PIPE_START_X, DEFAULT_GAP, DEFAULT_SPEED, PIPE_WIDTH, PIPE_HEIGHT);
    }

    /**
     * Constructor for Pipe class with custom parameters.
     *
     * @param xPosition x position of the pipe
     * @param gap gap between top and bottom pipes
     * @param speed speed of the pipe movement
     * @param width width of the pipe
     * @param height height of the pipe
     */
    public Pipe(int xPosition, int gap, int speed, int width, int height) {
        this.xPosition = xPosition;
        this.gap = gap;
        this.speed = speed;
        this.width = width;
        this.height = height;
        this.passed = false;
        generate();
    }

    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe height accordingly.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 350)
        int maxTopPipeHeight = height - gap - 50;
        this.topPipeHeight = (int) (Math.random() * maxTopPipeHeight) + 50;
        this.bottomPipeHeight = height - topPipeHeight - gap;
        this.passed = false;
    }

    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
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
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the gap between pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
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
     * Sets the passed flag to true.
     * Called when the bird passes through the pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}