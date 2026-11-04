/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position with random heights.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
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
     * Generates new pipe heights for the next pipe pair.
     * The gap remains constant while heights are randomized within constraints.
     */
    public void generate() {
        // Generate random heights for top and bottom pipes
        // Ensure that both pipes fit within the screen and maintain the gap
        int maxTopHeight = 300;  // Maximum height for top pipe
        int minTopHeight = 100;  // Minimum height for top pipe
        
        // Generate a random height for the top pipe
        this.topPipeHeight = (int) (Math.random() * (maxTopHeight - minTopHeight) + minTopHeight);
        
        // Calculate the bottom pipe height to maintain the gap
        this.bottomPipeHeight = 400 - this.topPipeHeight - PIPE_GAP;
        
        // Reset the passed flag when generating a new pipe
        this.passed = false;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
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
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed status of the pipe.
     *
     * @param passed the new passed status
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
    
    /**
     * Checks if the pipe is off the screen.
     *
     * @return true if the pipe is off the screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}