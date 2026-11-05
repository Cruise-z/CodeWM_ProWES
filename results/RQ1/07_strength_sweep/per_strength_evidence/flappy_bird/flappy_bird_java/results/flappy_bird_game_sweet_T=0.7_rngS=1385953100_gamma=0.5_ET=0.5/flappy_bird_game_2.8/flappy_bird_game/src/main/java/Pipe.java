/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The gap size between the top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe */
    private int topPipeHeight;
    
    /** The height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** The minimum height for a pipe */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe */
    private static final int MAX_PIPE_HEIGHT = 300;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed = false;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * The pipe heights are randomly generated within valid bounds.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures that the gap remains consistent and that pipes stay within bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        // Calculate the bottom pipe height based on the gap and screen height
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        // Reset the passed flag when generating a new pipe
        this.passed = false;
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
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     * 
     * @return the gap size
     */
    public static int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return the pipe width
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the bird has passed this pipe.
     * 
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}