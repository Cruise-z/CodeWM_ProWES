/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** X-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between the top and bottom pipes */
    private int gap;
    
    /** Speed at which the pipe moves */
    private int speed;
    
    /**
     * Constructor initializes the pipe with default values
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.speed = PIPE_SPEED;
    }
    
    /**
     * Move the pipe to the left
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate a new pipe with random height for the top pipe
     * The bottom pipe height is calculated based on the gap and top pipe height
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 500 - this.topPipeHeight - this.gap;
        this.xPosition = DEFAULT_X_POSITION;
    }
    
    /**
     * Get the x-coordinate position of the pipe
     *
     * @return x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the gap between the top and bottom pipes
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Check if the pipe has moved off the screen to the left
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}