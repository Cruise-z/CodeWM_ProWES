/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int DEFAULT_WIDTH = 60;
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 300;
    /** Default starting x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default y position of the top pipe */
    private static final int DEFAULT_TOP_Y_POSITION = 0;

    /** X coordinate of the pipe */
    private int x;
    /** Y coordinate of the top pipe */
    private int topY;
    /** Height of the top pipe */
    private int topHeight;
    /** Width of the pipe */
    private int width;
    /** Gap between top and bottom pipes */
    private int gap;
    /** Speed at which the pipe moves */
    private int speed;

    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.x = DEFAULT_X_POSITION;
        this.topY = DEFAULT_TOP_Y_POSITION;
        this.topHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
    }

    /**
     * Constructor to initialize the pipe with specified parameters.
     *
     * @param x          x position of the pipe
     * @param topY       y position of the top pipe
     * @param topHeight  height of the top pipe
     * @param width      width of the pipe
     * @param gap        gap between top and bottom pipes
     * @param speed      speed of the pipe movement
     */
    public Pipe(int x, int topY, int topHeight, int width, int gap, int speed) {
        this.x = x;
        this.topY = topY;
        this.topHeight = topHeight;
        this.width = width;
        this.gap = gap;
        this.speed = speed;
    }

    /**
     * Moves the pipe horizontally to the left.
     */
    public void move() {
        x -= speed;
    }

    /**
     * Generates a new pipe with random top height.
     * The bottom pipe's position is calculated based on the top pipe's height,
     * ensuring a consistent gap.
     *
     * @param screenWidth  width of the screen
     * @param screenHeight height of the screen
     */
    public void generate(int screenWidth, int screenHeight) {
        // Generate a random height for the top pipe (between 50 and screenHeight - gap - 50)
        int maxTopHeight = screenHeight - gap - 50;
        int minTopHeight = 50;
        int randomTopHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight));
        
        this.topHeight = randomTopHeight;
        this.x = screenWidth;
    }

    /**
     * Gets the x coordinate of the pipe.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the top pipe.
     *
     * @return y coordinate of the top pipe
     */
    public int getTopY() {
        return topY;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }

    /**
     * Gets the speed of the pipe.
     *
     * @return speed of the pipe
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth width of the screen
     * @return true if pipe is off screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + width < 0;
    }

    /**
     * Calculates the y coordinate of the bottom pipe.
     *
     * @param screenHeight height of the screen
     * @return y coordinate of the bottom pipe
     */
    public int getBottomY(int screenHeight) {
        return topHeight + gap;
    }

    /**
     * Calculates the height of the bottom pipe.
     *
     * @param screenHeight height of the screen
     * @return height of the bottom pipe
     */
    public int getBottomHeight(int screenHeight) {
        return screenHeight - topHeight - gap;
    }
}