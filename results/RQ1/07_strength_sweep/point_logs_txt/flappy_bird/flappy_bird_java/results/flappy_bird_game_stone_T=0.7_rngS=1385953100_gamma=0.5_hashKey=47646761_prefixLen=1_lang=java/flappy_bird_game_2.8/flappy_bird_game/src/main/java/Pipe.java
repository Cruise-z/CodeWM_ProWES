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
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    
    /** Speed at which the pipe moves */
    private final int speed;
    
    /** Height of the pipe */
    private final int pipeHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_SPEED, DEFAULT_PIPE_HEIGHT, DEFAULT_PIPE_WIDTH);
    }
    
    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition Initial x position
     * @param gapSize Gap size between pipes
     * @param speed Movement speed
     * @param pipeHeight Height of the pipe
     * @param pipeWidth Width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int speed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.speed = speed;
        this.pipeHeight = pipeHeight;
        this.pipeWidth = pipeWidth;
        this.passed = false;
        this.topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize - 50)) + 50;
        this.bottomPipeHeight = pipeHeight - topPipeHeight - gapSize;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height.
     * Resets the pipe's position and generates a new random height for the top pipe.
     */
    public void generate() {
        this.xPosition = 400;
        this.topPipeHeight = (int) (Math.random() * (pipeHeight - gapSize - 50)) + 50;
        this.bottomPipeHeight = pipeHeight - topPipeHeight - gapSize;
        this.passed = false;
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
     * Gets the gap size between top and bottom pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed of the pipe.
     *
     * @return speed
     */
    public int getSpeed() {
        return speed;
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
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void setPassed() {
        this.passed = true;
    }
}