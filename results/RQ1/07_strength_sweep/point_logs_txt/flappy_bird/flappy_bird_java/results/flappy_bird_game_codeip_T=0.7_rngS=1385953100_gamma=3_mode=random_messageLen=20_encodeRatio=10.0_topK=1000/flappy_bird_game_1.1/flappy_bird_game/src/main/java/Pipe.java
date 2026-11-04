/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** The x-coordinate of the pipe's position */
    private double xPosition;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double PIPE_GAP = 150.0;
    
    /** The width of the pipes */
    private static final double PIPE_WIDTH = 80.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for pipes */
    private static final double MAX_PIPE_HEIGHT = 400.0;
    
    /** The initial x-position of the pipe */
    private static final double INITIAL_X_POSITION = 600.0;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe's position and generates random heights.
     */
    public Pipe() {
        this.xPosition = INITIAL_X_POSITION;
        generate();
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x-position based on the pipe speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates random heights for the top and bottom pipes.
     * Ensures the gap between pipes remains constant and within bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe
        topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height based on the gap
        bottomPipeHeight = 600.0 - topPipeHeight - PIPE_GAP;
        
        // Reset x position to initial position
        xPosition = INITIAL_X_POSITION;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the current x-position of the pipe.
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
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipes.
     *
     * @return the width of the pipes
     */
    public static double getPipeWidth() {
        return PIPE_WIDTH;
    }
}