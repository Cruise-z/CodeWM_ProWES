/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 350;

    /**
     * Creates a new pipe at the specified x-position.
     * Generates random heights for the top and bottom pipes.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the pipe heights are within valid ranges and maintains the pipe gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = (int) (Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT) + MIN_TOP_PIPE_HEIGHT);
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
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
     * Gets the height of the bottom pipe.
     * Calculated based on the top pipe height and the pipe gap.
     *
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return 400 - topPipeHeight - PIPE_GAP;
    }

    /**
     * Gets the y-coordinate of the top pipe.
     * The top pipe starts at the top of the screen.
     *
     * @return the y-coordinate of the top pipe
     */
    public int getTopPipeY() {
        return 0;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     * Calculated based on the top pipe height and the pipe gap.
     *
     * @return the y-coordinate of the bottom pipe
     */
    public int getBottomPipeY() {
        return topPipeHeight + PIPE_GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}