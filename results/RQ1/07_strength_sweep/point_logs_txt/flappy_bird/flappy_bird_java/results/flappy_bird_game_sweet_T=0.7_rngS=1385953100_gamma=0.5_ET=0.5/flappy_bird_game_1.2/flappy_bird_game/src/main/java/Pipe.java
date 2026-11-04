/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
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
    private static final double INITIAL_X_POSITION = 800.0;
    
    /**
     * Creates a new pipe instance at the initial position with random heights.
     */
    public Pipe() {
        this.xPosition = INITIAL_X_POSITION;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random pipe heights for the top and bottom pipes.
     * Ensures the pipes fit within the game window and maintain the required gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = 600.0 - topPipeHeight - PIPE_GAP;
        
        // Reset x position to the initial position
        this.xPosition = INITIAL_X_POSITION;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     * 
     * @return The x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return The height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return The height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipes.
     * 
     * @return The width of the pipes
     */
    public double getPipeWidth() {
        return PIPE_WIDTH;
    }
}