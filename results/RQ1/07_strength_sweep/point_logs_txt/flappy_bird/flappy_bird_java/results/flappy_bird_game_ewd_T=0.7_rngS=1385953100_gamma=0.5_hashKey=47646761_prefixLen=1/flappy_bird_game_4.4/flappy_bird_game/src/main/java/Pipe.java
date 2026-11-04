/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position within the game.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double PIPE_GAP = 150.0;
    
    /** The width of the pipe */
    private static final double PIPE_WIDTH = 60.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for a pipe */
    private static final double MAX_PIPE_HEIGHT = 400.0;

    /**
     * Constructs a new Pipe object at the specified x-coordinate.
     * The pipe height is randomly generated within valid bounds.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = generateRandomHeight();
    }

    /**
     * Generates a random height for the pipe within valid bounds.
     *
     * @return a random pipe height
     */
    private double generateRandomHeight() {
        return MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        x -= PIPE_SPEED;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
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
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the y-coordinate of the top pipe's bottom edge.
     *
     * @return the y-coordinate of the top pipe's bottom edge
     */
    public double getTopPipeBottomY() {
        return topHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe's top edge.
     *
     * @return the y-coordinate of the bottom pipe's top edge
     */
    public double getBottomPipeTopY() {
        return topHeight + PIPE_GAP;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public double getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the pipe gap
     */
    public double getPipeGap() {
        return PIPE_GAP;
    }
}