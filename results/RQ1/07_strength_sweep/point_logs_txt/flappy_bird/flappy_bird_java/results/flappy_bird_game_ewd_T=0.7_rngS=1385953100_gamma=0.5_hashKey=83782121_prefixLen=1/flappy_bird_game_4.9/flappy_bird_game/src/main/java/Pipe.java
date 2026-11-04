/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top part of the pipe */
    private double topHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which the pipe moves leftward */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe */
    private static final int MAX_TOP_HEIGHT = 300;

    /**
     * Constructs a new Pipe object at the specified x-coordinate.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = generateRandomTopHeight();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a random height for the top part of the pipe.
     *
     * @return a randomly generated top height within valid bounds
     */
    private double generateRandomTopHeight() {
        return MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @param screenWidth the width of the screen
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + PIPE_WIDTH < 0;
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the height of the top part of the pipe.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the y-coordinate of the bottom part of the pipe.
     *
     * @return the y-coordinate of the bottom pipe
     */
    public double getBottomY() {
        return topHeight + GAP;
    }

    /**
     * Gets the height of the bottom part of the pipe.
     *
     * @return the bottom height
     */
    public double getBottomHeight() {
        return 400 - topHeight - GAP;
    }
}