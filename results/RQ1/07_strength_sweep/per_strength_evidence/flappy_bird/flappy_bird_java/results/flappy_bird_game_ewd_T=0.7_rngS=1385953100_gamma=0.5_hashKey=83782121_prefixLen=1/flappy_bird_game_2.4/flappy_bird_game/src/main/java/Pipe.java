/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 300;

    /**
     * Creates a new pipe at the specified x-coordinate.
     * Generates random heights for the top and bottom pipes.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * The pipe moves at a constant speed.
     */
    public void move() {
        x -= PIPE_SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap is maintained and pipe heights are within valid ranges.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height to maintain the gap
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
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
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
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
     * Gets the gap size between pipes.
     *
     * @return the gap size
     */
    public int getGapSize() {
        return GAP_SIZE;
    }
}