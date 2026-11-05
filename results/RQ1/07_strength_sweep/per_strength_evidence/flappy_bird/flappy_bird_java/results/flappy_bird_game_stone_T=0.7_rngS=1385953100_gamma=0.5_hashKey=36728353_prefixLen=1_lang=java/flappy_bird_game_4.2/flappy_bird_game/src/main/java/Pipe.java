/**
 * Represents a pipe in the Flappy Bird game.
 * This class handles the pipe's generation, movement, and position.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which the pipe moves horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe */
    private static final int MAX_PIPE_HEIGHT = 350;
    
    /**
     * Creates a new pipe at the specified x-position.
     * The pipe heights are randomly generated within valid ranges.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap between pipes remains constant.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT) + MIN_PIPE_HEIGHT;
        
        // Calculate the bottom pipe height to maintain the gap
        this.bottomPipeHeight = 400 - topPipeHeight - PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -PIPE_WIDTH;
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
     * Sets the x-coordinate of the pipe.
     *
     * @param xPosition the new x-coordinate
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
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
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the pipe gap
     */
    public int getPipeGap() {
        return PIPE_GAP;
    }
}