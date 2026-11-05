/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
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
    /** Gap between the top and bottom pipes */
    private int gapSize;
    /** Speed at which the pipe moves */
    private int speed;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe,
     * and calculates the corresponding bottom pipe height.
     * The gap between pipes remains constant.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        // Calculate bottom pipe height to maintain the gap
        this.bottomPipeHeight = 500 - topPipeHeight - gapSize;
        // Reset x position to the right side
        this.xPosition = DEFAULT_X_POSITION;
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