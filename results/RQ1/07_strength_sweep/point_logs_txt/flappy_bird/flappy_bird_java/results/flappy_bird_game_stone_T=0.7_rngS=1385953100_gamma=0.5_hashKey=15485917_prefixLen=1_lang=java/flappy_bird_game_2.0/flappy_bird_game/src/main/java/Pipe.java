/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The y-coordinate of the top pipe */
    private double topPipeHeight;
    
    /** The y-coordinate of the bottom pipe */
    private double bottomPipeYPosition;
    
    /** The width of the pipe */
    private static final int WIDTH = 50;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The speed at which the pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe */
    private static final int MAX_TOP_PIPE_HEIGHT = 350;

    /**
     * Constructs a new Pipe object at the specified x position.
     * The pipe height and position are randomly generated.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates a new random pipe height and position.
     * This method creates a new pipe with a random height for the top pipe,
     * and calculates the corresponding bottom pipe position.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_TOP_PIPE_HEIGHT + Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT);
        
        // Calculate the y-position of the bottom pipe
        this.bottomPipeYPosition = topPipeHeight + GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + WIDTH < 0;
    }

    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-position of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     *
     * @return the y-position of the bottom pipe
     */
    public double getBottomPipeYPosition() {
        return bottomPipeYPosition;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGap() {
        return GAP;
    }
}