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
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition the initial x position of the pipe
     * @param topPipeHeight the height of the top pipe
     * @param bottomPipeHeight the height of the bottom pipe
     * @param gapSize the gap between the top and bottom pipes
     * @param speed the speed at which the pipe moves
     */
    public Pipe(int xPosition, int topPipeHeight, int bottomPipeHeight, int gapSize, int speed) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.gapSize = gapSize;
        this.speed = speed;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random heights while maintaining the gap.
     * The top pipe height is randomly chosen within valid bounds,
     * and the bottom pipe height is calculated accordingly.
     *
     * @param windowHeight the height of the game window
     */
    public void generate(int windowHeight) {
        // Randomly determine the top pipe height (between 50 and windowHeight - gapSize - 50)
        int maxTopHeight = windowHeight - gapSize - 50;
        int minTopHeight = 50;
        this.topPipeHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight));
        
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.bottomPipeHeight = windowHeight - this.topPipeHeight - gapSize;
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
     * Gets the speed of the pipe.
     *
     * @return the speed
     */
    public int getSpeed() {
        return speed;
    }
    
    /**
     * Sets the x position of the pipe.
     *
     * @param xPosition the new x position
     */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth the width of the screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return xPosition + PIPE_WIDTH < 0;
    }
}