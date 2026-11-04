/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top part of the pipe */
    private double topHeight;
    
    /** The height of the bottom part of the pipe */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe */
    private static final int MAX_TOP_HEIGHT = 350;

    /**
     * Creates a new pipe at the specified x position.
     * The pipe heights are randomly generated within valid ranges.
     *
     * @param x the x-coordinate where the pipe will be created
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Generates new random pipe heights.
     * Ensures the pipe heights are within valid ranges and leave enough space for the bird.
     */
    public void generate() {
        // Generate a random height for the top pipe between min and max values
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
        
        // Calculate the bottom pipe height based on the top height and pipe gap
        this.bottomHeight = 500 - topHeight - PIPE_GAP;
    }

    /**
     * Updates the pipe's position by moving it leftward.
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
     * Gets the height of the top part of the pipe.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the height of the bottom part of the pipe.
     *
     * @return the bottom height
     */
    public double getBottomHeight() {
        return bottomHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the pipe gap
     */
    public int getGap() {
        return PIPE_GAP;
    }
}