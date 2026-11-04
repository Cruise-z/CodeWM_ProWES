/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles pipe generation, movement, and position.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The y-coordinate of the top pipe. */
    private double topPipeY;
    
    /** The height of the top pipe. */
    private double topPipeHeight;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomPipeY;
    
    /** The height of the bottom pipe. */
    private double bottomPipeHeight;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 52;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe. */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** The screen width for pipe generation. */
    private static final int SCREEN_WIDTH = 400;
    
    /** The screen height for pipe generation. */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Creates a new Pipe instance at the specified x-position.
     * 
     * @param xPosition The initial x-coordinate of the pipe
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
     * Generates new pipe heights at a random position.
     * The top pipe height is randomly chosen between MIN_PIPE_HEIGHT and MAX_PIPE_HEIGHT,
     * while ensuring the gap between pipes remains constant.
     */
    public void generate() {
        // Generate a random height for the top pipe
        topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height to maintain the gap
        bottomPipeHeight = SCREEN_HEIGHT - topPipeHeight - PIPE_GAP;
        
        // Set the y positions of both pipes
        topPipeY = 0;
        bottomPipeY = topPipeHeight + PIPE_GAP;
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
     * Gets the x-coordinate of the pipe.
     * 
     * @return The x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the y-coordinate of the top pipe.
     * 
     * @return The y-coordinate of the top pipe
     */
    public double getTopPipeY() {
        return topPipeY;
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
     * Gets the y-coordinate of the bottom pipe.
     * 
     * @return The y-coordinate of the bottom pipe
     */
    public double getBottomPipeY() {
        return bottomPipeY;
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
     * Gets the width of the pipe.
     * 
     * @return The width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
}