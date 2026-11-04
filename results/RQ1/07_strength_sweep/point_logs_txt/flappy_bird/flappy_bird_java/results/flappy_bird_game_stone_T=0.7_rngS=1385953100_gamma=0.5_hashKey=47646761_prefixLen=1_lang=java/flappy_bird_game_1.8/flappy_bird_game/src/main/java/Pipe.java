/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The gap between top and bottom pipes */
    private static final double PIPE_GAP = 150.0;
    
    /** The width of the pipe */
    private static final double PIPE_WIDTH = 60.0;
    
    /** The speed at which pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for a pipe */
    private static final double MAX_PIPE_HEIGHT = 350.0;
    
    /** The initial x position of the pipe */
    private static final double INITIAL_X = 500.0;
    
    /**
     * Constructs a new Pipe object with default position and height.
     */
    public Pipe() {
        this.x = INITIAL_X;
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
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + PIPE_WIDTH < 0;
    }
    
    /**
     * Resets the pipe's position to the right side of the screen
     * and generates a new random height.
     */
    public void reset() {
        this.x = INITIAL_X;
        this.topHeight = generateRandomHeight();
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
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public double getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return the pipe gap
     */
    public double getPipeGap() {
        return PIPE_GAP;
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
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomPipeHeight() {
        return 400 - topHeight - PIPE_GAP;
    }
}