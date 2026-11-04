/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Speed at which the pipe moves */
    private int speed;
    
    /** Gap between top and bottom pipes */
    private int gapSize;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.speed = DEFAULT_SPEED;
        this.gapSize = DEFAULT_GAP_SIZE;
    }
    
    /**
     * Constructs a new Pipe with specified parameters.
     *
     * @param xPosition x position of the pipe
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeHeight height of the bottom pipe
     * @param speed speed of the pipe movement
     * @param gapSize gap between top and bottom pipes
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight, int speed, int gapSize) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.speed = speed;
        this.gapSize = gapSize;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random heights while maintaining the gap.
     * 
     * @param screenHeight height of the game screen
     * @param minHeight minimum height for pipes
     * @param maxHeight maximum height for pipes
     */
    public void generate(int screenHeight, int minHeight, int maxHeight) {
        // Generate random height for top pipe within constraints
        int randomTopHeight = minHeight + (int)(Math.random() * (maxHeight - minHeight));
        
        // Calculate bottom pipe height based on screen height, gap, and top pipe height
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = screenHeight - randomTopHeight - gapSize;
        
        // Reset x position to the right edge of the screen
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
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return xPosition + PIPE_WIDTH < 0;
    }
}