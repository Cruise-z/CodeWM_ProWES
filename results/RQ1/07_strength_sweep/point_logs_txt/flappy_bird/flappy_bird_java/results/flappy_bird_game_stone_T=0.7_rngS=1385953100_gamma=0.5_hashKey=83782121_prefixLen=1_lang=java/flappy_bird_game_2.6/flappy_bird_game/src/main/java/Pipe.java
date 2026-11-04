/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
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
    
    /** The speed at which the pipe moves horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;
    
    /** Indicates whether the pipe has been passed by the bird. */
    private boolean passed;

    /**
     * Creates a new Pipe instance at the specified x-coordinate.
     * The pipe's top height is randomly generated within valid bounds.
     *
     * @param x The initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
        this.passed = false;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen with a random height.
     * This method creates a new pipe instance for the next obstacle.
     *
     * @return A new Pipe instance positioned at the right edge of the screen
     */
    public static Pipe generate() {
        return new Pipe(800); // Assuming screen width is 800
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return The x-coordinate of the pipe
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the height of the top part of the pipe.
     *
     * @return The height of the top pipe
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGap() {
        return GAP;
    }

    /**
     * Gets the y-coordinate of the bottom pipe's top edge.
     * This represents where the bottom pipe starts vertically.
     *
     * @return The y-coordinate of the bottom pipe's top edge
     */
    public double getBottomStartY() {
        return topHeight + GAP;
    }

    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}