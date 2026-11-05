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
     * Generates a new pipe with random height for the gap.
     * The gap is positioned randomly within the screen bounds.
     * 
     * @param screenHeight the height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random height for the gap
        int randomGapPosition = (int) (Math.random() * (screenHeight - gapSize - 100)) + 50;
        
        // Calculate top and bottom pipe heights
        this.topPipeHeight = randomGapPosition;
        this.bottomPipeHeight = screenHeight - randomGapPosition - gapSize;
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
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @param screenWidth the width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return xPosition + PIPE_WIDTH < 0;
    }
}