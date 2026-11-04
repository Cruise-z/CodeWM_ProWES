/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    /** Maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 400;
    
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
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = calculateRandomTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
    }
    
    /**
     * Calculates a random height for the top pipe.
     * 
     * @return a random height for the top pipe
     */
    private int calculateRandomTopPipeHeight() {
        return MIN_PIPE_HEIGHT + (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
    }
    
    /**
     * Calculates the height of the bottom pipe based on the top pipe height and gap size.
     * 
     * @return the height of the bottom pipe
     */
    private int calculateBottomPipeHeight() {
        return 600 - topPipeHeight - gapSize;
    }
    
    /**
     * Moves the pipe to the left by the speed amount.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random heights.
     * Resets the pipe's x position to the right side of the screen and recalculates heights.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = calculateRandomTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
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
}