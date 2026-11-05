/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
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
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
    }
    
    /**
     * Moves the pipe to the left by its speed.
     * Updates the pipe's x position to simulate movement.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the gap.
     * This method sets random heights for both top and bottom pipes
     * while maintaining the gap size and ensuring the pipes fit within the screen.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 350)
        int randomTopHeight = 50 + (int)(Math.random() * 300);
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 600 - randomTopHeight - gapSize;
        
        // Reset x position to the right side of the screen
        this.xPosition = DEFAULT_X_POSITION;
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
     * Gets the gap size between the top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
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
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}