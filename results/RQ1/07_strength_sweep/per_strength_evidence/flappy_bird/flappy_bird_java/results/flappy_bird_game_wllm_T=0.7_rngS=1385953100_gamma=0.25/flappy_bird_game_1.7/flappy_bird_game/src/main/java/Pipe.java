/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 80;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 200;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 5;
    
    /** Default x position where pipes start */
    private static final int PIPE_START_X = 800;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 300;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 300;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = PIPE_START_X;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
        this.passedBird = false;
    }
    
    /**
     * Move the pipe horizontally to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generate a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 400
        int randomTopHeight = 50 + (int)(Math.random() * 350);
        
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 600 - randomTopHeight - PIPE_GAP;
        this.xPosition = PIPE_START_X;
        this.passedBird = false;
    }
    
    /**
     * Get the current x position of the pipe.
     * 
     * @return The x coordinate of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe.
     * 
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     * 
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Check if the pipe has passed the bird.
     * 
     * @return True if pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Mark the pipe as having passed the bird.
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
    
    /**
     * Check if the pipe is off-screen (moved completely to the left).
     * 
     * @return True if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}