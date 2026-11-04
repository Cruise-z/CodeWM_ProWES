/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double x;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int GAP = 150;
    
    /** The width of the pipe. */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;

    /**
     * Creates a new Pipe instance at the specified x position.
     * Randomly generates the top height for the pipe.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen.
     * This method creates a new pipe with a random top height.
     *
     * @return a new Pipe instance positioned at the right edge
     */
    public static Pipe generate() {
        return new Pipe(800); // Assuming screen width is 800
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
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the y-coordinate of the bottom part of the pipe.
     * This is calculated based on the top height and the gap.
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
        return 400 - topHeight - GAP; // Assuming screen height is 400
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + WIDTH < 0;
    }
}