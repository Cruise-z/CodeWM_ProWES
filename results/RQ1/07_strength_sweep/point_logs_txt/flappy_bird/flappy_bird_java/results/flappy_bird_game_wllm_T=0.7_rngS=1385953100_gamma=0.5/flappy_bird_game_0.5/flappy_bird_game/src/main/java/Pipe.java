/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between the top and bottom pipes */
    private int gapSize;
    
    /** Speed at which the pipes move */
    private int pipeSpeed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
    }
    
    /**
     * Move the pipe to the left by the pipe speed.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Generate a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap size.
     * 
     * @param screenHeight the height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random height for the top pipe between 50 and screenHeight - gapSize - 50
        this.topPipeHeight = 50 + (int)(Math.random() * (screenHeight - gapSize - 100));
        this.bottomPipeHeight = screenHeight - topPipeHeight - gapSize;
        this.xPosition = DEFAULT_X_POSITION;
    }
    
    /**
     * Get the x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the gap size between the top and bottom pipes.
     *
     * @return gap size between the pipes
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Get the pipe speed.
     *
     * @return pipe speed
     */
    public int getPipeSpeed() {
        return pipeSpeed;
    }
}