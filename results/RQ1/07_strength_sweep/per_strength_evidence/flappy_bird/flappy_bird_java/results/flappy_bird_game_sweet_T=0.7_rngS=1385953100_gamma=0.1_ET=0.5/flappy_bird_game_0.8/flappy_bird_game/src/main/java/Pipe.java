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
    private static final int DEFAULT_WIDTH = 80;
    /** Default height of the pipe */
    private static final int DEFAULT_HEIGHT = 500;
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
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
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP, DEFAULT_SPEED, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition initial x position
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
        this.topPipeHeight = (int) (Math.random() * (height - gap - 100)) + 50;
        this.bottomPipeHeight = height - topPipeHeight - gap;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generates a new pipe with random height.
     * This method resets the pipe to the right side with a new random height.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = (int) (Math.random() * (height - gap - 100)) + 50;
        this.bottomPipeHeight = height - topPipeHeight - gap;
        this.passed = false;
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
     * Gets the gap between the top and bottom pipes.
     *
     * @return gap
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
     * Marks the pipe as passed.
     */
    public void setPassed() {
        this.passed = true;
    }

    /**
     * Checks if the pipe is off-screen (to the left).
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
}