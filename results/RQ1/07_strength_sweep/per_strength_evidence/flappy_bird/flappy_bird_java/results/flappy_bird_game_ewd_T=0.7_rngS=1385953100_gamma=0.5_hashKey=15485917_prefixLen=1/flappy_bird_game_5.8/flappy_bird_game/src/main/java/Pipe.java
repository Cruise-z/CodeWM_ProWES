/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The y-coordinate of the top pipe. */
    private double topPipeHeight;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomPipeY;
    
    /** The height of the gap between the pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which the pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 300;
    
    /** The screen width for pipe generation. */
    private static final int SCREEN_WIDTH = 400;

    /**
     * Constructs a new Pipe object at the specified x-position.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates a new pipe with random height for the top pipe,
     * and calculates the appropriate position for the bottom pipe.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_TOP_PIPE_HEIGHT + Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT);
        
        // Calculate the y-position of the bottom pipe
        this.bottomPipeY = topPipeHeight + PIPE_GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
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
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     *
     * @return the bottom pipe y-coordinate
     */
    public double getBottomPipeY() {
        return bottomPipeY;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
}