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
     * Generates random heights for the top and bottom pipes.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        generate();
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
     * Ensures the gap remains constant and pipes fit within screen bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 350)
        int maxTopHeight = 350;
        int minTopHeight = 50;
        this.topPipeHeight = (int) (Math.random() * (maxTopHeight - minTopHeight) + minTopHeight);
        
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        
        // Reset the passed flag when generating a new pipe
        this.passed = false;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     * A pipe is considered passed when the bird's x position exceeds the pipe's x position.
     *
     * @param birdXPosition The x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed(int birdXPosition) {
        // Check if the bird has passed the pipe (bird's x position is greater than pipe's x position)
        if (!passed && birdXPosition > xPosition) {
            passed = true;
            return true;
        }
        return false;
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
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}