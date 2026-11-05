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
    
    /** The speed at which the pipe moves leftward */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final double MIN_TOP_HEIGHT = 50.0;
    
    /** The maximum height for the top pipe */
    private static final double MAX_TOP_HEIGHT = 350.0;

    /**
     * Creates a new pipe at the specified x-coordinate.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen.
     *
     * @param screenWidth the width of the screen
     * @return a new Pipe instance
     */
    public static Pipe generate(double screenWidth) {
        return new Pipe(screenWidth);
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
     * Gets the y-coordinate of the top of the bottom pipe.
     *
     * @return the y-coordinate of the bottom pipe's top
     */
    public double getBottomPipeTopY() {
        return topHeight + GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth the width of the screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(double screenWidth) {
        return x + WIDTH < 0;
    }
}