/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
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
    
    /** Gap between the top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /**
     * Constructor initializes the pipe with default values.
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
     * This method updates the pipe's position in each game tick.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap size and screen height.
     * 
     * @param screenHeight The height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random height for the top pipe between 50 and screenHeight - gapSize - 50
        this.topPipeHeight = 50 + (int)(Math.random() * (screenHeight - gapSize - 100));
        this.bottomPipeHeight = screenHeight - topPipeHeight - gapSize;
        this.xPosition = DEFAULT_X_POSITION;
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
     * Gets the gap size between the top and bottom pipes.
     * 
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed of the pipe movement.
     * 
     * @return The pipe speed
     */
    public int getSpeed() {
        return speed;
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
     * Gets the width of the pipe.
     * 
     * @return The pipe width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
}