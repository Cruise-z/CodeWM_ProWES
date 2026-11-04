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
     * Constructs a new Pipe with specified parameters.
     * 
     * @param xPosition the initial x position of the pipe
     * @param topPipeHeight the height of the top pipe
     * @param bottomPipeHeight the height of the bottom pipe
     * @param gapSize the gap between the pipes
     * @param speed the speed of the pipe movement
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
     * Generates a new pipe with random heights and positions.
     * This method can be used to create new pipe obstacles.
     * 
     * @param screenWidth the width of the game screen
     * @param screenHeight the height of the game screen
     * @return a new Pipe instance with randomized properties
     */
    public static Pipe generate(int screenWidth, int screenHeight) {
        // Randomly determine the height of the top pipe
        int randomTopHeight = (int) (Math.random() * (screenHeight - DEFAULT_GAP_SIZE - 100)) + 50;
        
        // Calculate the height of the bottom pipe based on the top pipe height and gap
        int bottomPipeHeight = screenHeight - randomTopHeight - DEFAULT_GAP_SIZE;
        
        // Create a new pipe with the calculated properties
        return new Pipe(screenWidth, randomTopHeight, bottomPipeHeight, DEFAULT_GAP_SIZE, PIPE_SPEED);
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
     * Gets the gap size between the pipes.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed of the pipe movement.
     * 
     * @return the speed
     */
    public int getSpeed() {
        return speed;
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