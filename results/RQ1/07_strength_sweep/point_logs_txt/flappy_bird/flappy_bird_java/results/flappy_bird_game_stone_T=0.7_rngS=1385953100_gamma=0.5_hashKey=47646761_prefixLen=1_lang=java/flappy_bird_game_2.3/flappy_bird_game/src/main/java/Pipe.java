/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 800;
    
    /** Default gap size between top and bottom pipe */
    private static final int DEFAULT_GAP_SIZE = 200;
    
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 80;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 5;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipe */
    private final int gapSize;
    
    /** Pipe width */
    private final int pipeWidth;
    
    /** Movement speed of the pipe */
    private final int speed;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_PIPE_WIDTH, DEFAULT_SPEED);
    }
    
    /**
     * Constructs a new Pipe with specified properties.
     *
     * @param xPosition Initial x position
     * @param gapSize Gap size between pipes
     * @param pipeWidth Width of the pipe
     * @param speed Movement speed of the pipe
     */
    public Pipe(int xPosition, int gapSize, int pipeWidth, int speed) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.pipeWidth = pipeWidth;
        this.speed = speed;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates new random heights for the pipe.
     * Ensures the gap is maintained and pipes don't go out of bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int maxTopHeight = 400;
        int minTopHeight = 50;
        this.topPipeHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight));
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gapSize;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if pipe is off screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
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
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Gets the gap size between pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if pipe has been passed, false otherwise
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