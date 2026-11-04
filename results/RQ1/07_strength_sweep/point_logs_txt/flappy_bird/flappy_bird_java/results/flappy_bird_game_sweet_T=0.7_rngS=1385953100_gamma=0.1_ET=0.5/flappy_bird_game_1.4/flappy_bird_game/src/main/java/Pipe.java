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
    private static final int DEFAULT_PIPE_SPEED = 3;
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the top and bottom pipes */
    private final int gapSize;
    /** Speed at which the pipe moves */
    private final int pipeSpeed;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Height of the pipe */
    private final int pipeHeight;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_PIPE_SPEED, DEFAULT_PIPE_HEIGHT, DEFAULT_PIPE_WIDTH);
    }
    
    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition initial x position
     * @param gapSize gap between top and bottom pipes
     * @param pipeSpeed speed at which pipes move
     * @param pipeHeight height of the pipe
     * @param pipeWidth width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int pipeSpeed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.pipeSpeed = pipeSpeed;
        this.pipeHeight = pipeHeight;
        this.pipeWidth = pipeWidth;
        this.topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize)) + 1;
        this.bottomPipeHeight = pipeHeight - this.topPipeHeight - gapSize;
    }
    
    /**
     * Moves the pipe to the left.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Generates a new pipe with random height.
     * This method resets the pipe's position and generates a new random height for the top pipe.
     */
    public void generate() {
        xPosition = 400;
        topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize)) + 1;
        bottomPipeHeight = pipeHeight - topPipeHeight - gapSize;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if pipe is off screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
}