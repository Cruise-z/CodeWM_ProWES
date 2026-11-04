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
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Speed at which the pipe moves */
    private final int speed;
    
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    
    /** Top pipe y position */
    private int topPipeY;
    
    /** Bottom pipe y position */
    private int bottomPipeY;
    
    /** Flag indicating if pipe has passed the bird */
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
     * @param gapSize Gap size between top and bottom pipes
     * @param speed Movement speed
     * @param pipeHeight Total height of the pipe
     * @param pipeWidth Width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int speed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.speed = speed;
        this.pipeWidth = pipeWidth;
        this.passed = false;
        generate(pipeHeight);
    }
    
    /**
     * Generates pipe positions based on the pipe height.
     *
     * @param pipeHeight Total height of the pipe
     */
    public void generate(int pipeHeight) {
        // Randomly determine the height of the top pipe (between 50 and pipeHeight - gapSize - 50)
        this.topPipeHeight = 50 + (int)(Math.random() * (pipeHeight - gapSize - 100));
        this.bottomPipeHeight = pipeHeight - gapSize - topPipeHeight;
        
        // Calculate positions
        this.topPipeY = 0;
        this.bottomPipeY = topPipeHeight + gapSize;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off-screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @param birdXPosition X position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean checkPassed(int birdXPosition) {
        if (!passed && birdXPosition > xPosition + pipeWidth) {
            passed = true;
            return true;
        }
        return false;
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
     * Gets the y position of the top pipe.
     *
     * @return top pipe y position
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return bottom pipe y position
     */
    public int getBottomPipeY() {
        return bottomPipeY;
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
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
}