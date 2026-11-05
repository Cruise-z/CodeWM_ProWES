/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Height of the screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private int gapSize;
    /** Speed of the pipe movement */
    private int speed;
    
    /**
     * Constructs a new Pipe object with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
        this.topPipeHeight = generateRandomTopPipeHeight();
        this.bottomPipeHeight = SCREEN_HEIGHT - this.gapSize - this.topPipeHeight;
    }
    
    /**
     * Generates a random height for the top pipe.
     * 
     * @return a random height for the top pipe
     */
    private int generateRandomTopPipeHeight() {
        // Generate a random height between 50 and 400 for the top pipe
        return 50 + (int)(Math.random() * 350);
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with a random height.
     * This resets the pipe to the right side of the screen with a new random height.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = generateRandomTopPipeHeight();
        this.bottomPipeHeight = SCREEN_HEIGHT - this.gapSize - this.topPipeHeight;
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
     * Gets the gap size between the top and bottom pipes.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}