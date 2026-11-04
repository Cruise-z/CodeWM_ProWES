/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe segment. */
    private double topHeight;
    
    /** The gap between the top and bottom pipe segments. */
    private static final int GAP = 150;
    
    /** The width of the pipe segments. */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;

    /**
     * Creates a new pipe at the specified x-position.
     * Randomly generates the top pipe height within valid bounds.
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
     * This method creates a pipe that appears at the far right,
     * with a random top height.
     *
     * @return a new Pipe instance positioned at the right edge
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
     * Gets the height of the top pipe segment.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the width of the pipe segments.
     *
     * @return the width
     */
    public static int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipe segments.
     *
     * @return the gap
     */
    public static int getGap() {
        return GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + WIDTH < 0;
    }
}