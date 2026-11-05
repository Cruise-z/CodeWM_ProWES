/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe's left edge. */
    private double xPosition;
    
    /** The height of the top pipe segment. */
    private double topHeight;
    
    /** The height of the bottom pipe segment. */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipe segments. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe segments. */
    private static final int PIPE_WIDTH = 60;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe segment. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe segment. */
    private static final int MAX_PIPE_HEIGHT = 300;

    /**
     * Creates a new Pipe instance at the specified x-coordinate.
     * @param xPosition The initial x-coordinate of the pipe.
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.topHeight = generateRandomHeight();
        this.bottomHeight = 400 - PIPE_GAP - topHeight; // Assuming game height is 400
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates a random height for the top pipe segment.
     * @return A random height value between MIN_PIPE_HEIGHT and MAX_PIPE_HEIGHT.
     */
    private double generateRandomHeight() {
        return MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     * @return true if the pipe is no longer visible on the screen, false otherwise.
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }

    /**
     * Gets the current x-coordinate of the pipe.
     * @return The x-coordinate of the pipe's left edge.
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe segment.
     * @return The height of the top pipe segment.
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the height of the bottom pipe segment.
     * @return The height of the bottom pipe segment.
     */
    public double getBottomHeight() {
        return bottomHeight;
    }

    /**
     * Gets the width of the pipe segments.
     * @return The width of the pipe segments.
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipe segments.
     * @return The gap size between pipe segments.
     */
    public static int getPipeGap() {
        return PIPE_GAP;
    }
}