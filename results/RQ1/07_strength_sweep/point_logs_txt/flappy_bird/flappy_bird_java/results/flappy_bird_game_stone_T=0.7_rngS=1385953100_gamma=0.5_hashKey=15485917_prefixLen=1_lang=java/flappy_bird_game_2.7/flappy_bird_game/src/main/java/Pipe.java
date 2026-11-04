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
    private static final double PIPE_WIDTH = 80.0;
    
    /** The gap between the top and bottom pipes */
    private static final double PIPE_GAP = 200.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for a pipe */
    private static final double MAX_PIPE_HEIGHT = 400.0;
    
    /** The initial x-position of a pipe */
    private static final double INITIAL_X_POSITION = 600.0;

    /**
     * Constructs a new Pipe object at the specified position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Generates a new random pipe height and position.
     * This method sets the top pipe height and calculates the bottom pipe position.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the y-position of the bottom pipe
        this.bottomPipeYPosition = topPipeHeight + PIPE_GAP;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     * 
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
    }

    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-coordinate of the pipe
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
     * @return the y-coordinate of the bottom pipe
     */
    public double getBottomPipeYPosition() {
        return bottomPipeYPosition;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public double getPipeWidth() {
        return PIPE_WIDTH;
    }
}