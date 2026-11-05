/**
 * Represents a pipe in the Flappy Bird game.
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
     * Updates the pipe's position by moving it left.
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
        // Generate a random height for the top pipe (between 50 and 350)
        int randomTopHeight = 50 + (int)(Math.random() * 300);
        
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 600 - randomTopHeight - gapSize;
        
        // Reset x position to the right side of the screen
        this.xPosition = 400;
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
}