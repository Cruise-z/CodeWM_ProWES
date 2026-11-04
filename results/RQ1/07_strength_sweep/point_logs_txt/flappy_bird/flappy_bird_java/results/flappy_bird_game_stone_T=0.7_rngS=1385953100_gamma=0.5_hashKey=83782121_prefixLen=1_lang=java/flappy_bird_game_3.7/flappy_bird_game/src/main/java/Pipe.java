/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The gap between the top and bottom parts of the pipe. */
    private static final int GAP = 150;
    
    /** The width of the pipe. */
    private static final int WIDTH = 50;
    
    /** The speed at which the pipe moves leftward. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;

    /**
     * Constructs a new Pipe object at the specified x-position.
     * The pipe's top height is randomly generated within valid bounds.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        xPosition -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen.
     * The new pipe has a random top height within valid bounds.
     *
     * @return a new Pipe object positioned at the right edge
     */
    public static Pipe generate() {
        return new Pipe(800); // Assuming screen width is 800
    }

    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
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
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the gap between the top and bottom parts of the pipe.
     *
     * @return the gap
     */
    public int getGap() {
        return GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + WIDTH < 0;
    }
}