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
    private static final double GAP = 150.0;
    
    /** The width of the pipe */
    private static final double WIDTH = 50.0;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final double MIN_TOP_HEIGHT = 50.0;
    
    /** The maximum height for the top pipe */
    private static final double MAX_TOP_HEIGHT = 350.0;

    /**
     * Creates a new pipe at the specified x position.
     *
     * @param x the x-coordinate where the pipe will be created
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
     * Generates a random height for the top part of the pipe within valid bounds.
     *
     * @return a randomly generated top height
     */
    private double generateRandomTopHeight() {
        return MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + WIDTH < 0;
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
     * @return the width
     */
    public double getWidth() {
        return WIDTH;
    }

    /**
     * Gets the y-coordinate of the bottom edge of the top pipe.
     *
     * @return the y-coordinate of the bottom of the top pipe
     */
    public double getTopPipeBottomY() {
        return topHeight;
    }

    /**
     * Gets the y-coordinate of the top edge of the bottom pipe.
     *
     * @return the y-coordinate of the top of the bottom pipe
     */
    public double getBottomPipeTopY() {
        return topHeight + GAP;
    }

    /**
     * Gets the height of the bottom part of the pipe.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomHeight() {
        return 400 - topHeight - GAP;
    }
}