/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe segment. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe segments. */
    private static final int PIPE_WIDTH = 60;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe segment. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe segment. */
    private static final int MAX_PIPE_HEIGHT = 400;

    /**
     * Constructs a new Pipe object at the specified x position.
     * @param xPosition The initial x-coordinate of the pipe.
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.topPipeHeight = generateRandomHeight();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates a random height for the top pipe segment.
     * @return A random height between MIN_PIPE_HEIGHT and MAX_PIPE_HEIGHT.
     */
    private int generateRandomHeight() {
        return MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     * @return true if the pipe is off-screen, false otherwise.
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }

    /**
     * Gets the current x-coordinate of the pipe.
     * @return The x-position of the pipe.
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe segment.
     * @return The height of the top pipe.
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     * @return The pipe gap size.
     */
    public int getPipeGap() {
        return PIPE_GAP;
    }

    /**
     * Gets the width of the pipe segments.
     * @return The pipe width.
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
}