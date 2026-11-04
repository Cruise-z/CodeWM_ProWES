/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 60;
    /** Default speed at which pipes move left */
    private static final int DEFAULT_PIPE_SPEED = 3;
    /** Default height of the screen for pipe positioning */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    /** Default x position where pipes start appearing */
    private static final int DEFAULT_PIPE_SPAWN_X = 400;

    /** X position of the pipe */
    private int x;
    /** Y position of the top pipe */
    private int topPipeY;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Width of the pipe */
    private int width;
    /** Gap between top and bottom pipes */
    private int gap;
    /** Speed at which the pipe moves */
    private int speed;
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;

    /**
     * Constructor creates a new pipe at default position with random height.
     */
    public Pipe() {
        this.x = DEFAULT_PIPE_SPAWN_X;
        this.width = DEFAULT_PIPE_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_PIPE_SPEED;
        this.passed = false;
        generate();
    }

    /**
     * Generates a new set of pipe heights.
     * The top pipe height is randomly determined, and the bottom pipe height is calculated.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int maxTopHeight = DEFAULT_SCREEN_HEIGHT - gap - 50;
        int minTopHeight = 50;
        int randomTopHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight));
        
        this.topPipeY = 0;
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = DEFAULT_SCREEN_HEIGHT - randomTopHeight - gap;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= speed;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + width < 0;
    }

    /**
     * Checks if the bird has passed the pipe.
     * A pipe is considered passed when the bird's x position exceeds the pipe's x position.
     *
     * @param birdX The x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean checkPassed(int birdX) {
        if (!passed && birdX > x + width) {
            passed = true;
            return true;
        }
        return false;
    }

    /**
     * Gets the x position of the pipe.
     *
     * @return The x coordinate of the pipe
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y position of the top pipe.
     *
     * @return The y coordinate of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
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
     * Gets the gap between top and bottom pipes.
     *
     * @return The gap between pipes
     */
    public int getGap() {
        return gap;
    }

    /**
     * Gets the flag indicating if the pipe has been passed.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
}