/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 80;
    /** Minimum height for a pipe */
    private static final int MIN_PIPE_HEIGHT = 50;
    /** Maximum height for a pipe */
    private static final int MAX_PIPE_HEIGHT = 400;
    
    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Speed of the pipe movement */
    private int speed;
    /** Gap between top and bottom pipes */
    private int gap;
    
    /**
     * Constructs a new Pipe with default properties.
     * Initializes the pipe at the right edge of the screen with a random height.
     */
    public Pipe() {
        this.xPosition = 800; // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        generate();
    }
    
    /**
     * Generates new pipe heights and positions.
     * The top pipe height is randomly chosen within valid bounds,
     * and the bottom pipe height is calculated based on the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        // Calculate the bottom pipe height based on the gap and screen height
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gap;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved completely off the left side of the screen.
     * 
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the x position of the pipe.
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
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between the top and bottom pipes.
     * 
     * @return the gap
     */
    public int getGap() {
        return gap;
    }
}