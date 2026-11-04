/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position.
     * Generates random heights for the pipes.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        generate();
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to simulate movement.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap remains consistent and pipes don't go off-screen.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int maxTopHeight = 300;
        int minTopHeight = 50;
        this.topPipeHeight = (int) (Math.random() * (maxTopHeight - minTopHeight) + minTopHeight);
        
        // Calculate bottom pipe height based on gap size and screen height
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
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
     * Gets the current x position of the pipe.
     *
     * @return The x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap size between the pipes.
     *
     * @return The gap size between the pipes
     */
    public int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}