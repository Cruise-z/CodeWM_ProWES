/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    /** Maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 400;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the top and bottom pipes */
    private int gapSize;
    /** Speed of the pipe movement */
    private int speed;
    
    /**
     * Constructor initializes the pipe at default position with random heights.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_SPEED;
        generate();
    }
    
    /**
     * Generates new random heights for the pipes.
     * Ensures that the pipes fit within the game window and maintain the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.bottomPipeHeight = 600 - topPipeHeight - gapSize;
    }
    
    /**
     * Moves the pipe to the left, simulating the scrolling effect.
     * This method updates the pipe's x position based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Gets the current x position of the pipe.
     * 
     * @return The x coordinate of the pipe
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
     * Gets the gap size between the pipes.
     * 
     * @return The gap size between the pipes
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
    
    /**
     * Resets the pipe to its initial position.
     */
    public void reset() {
        this.xPosition = DEFAULT_X_POSITION;
    }
}