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
    
    /** X position of the pipe */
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
    
    /** Flag indicating if pipe has passed the bird */
    private boolean hasPassedBird;
    
    /**
     * Constructor for Pipe class with default values.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP_SIZE, DEFAULT_SPEED, DEFAULT_PIPE_HEIGHT, DEFAULT_PIPE_WIDTH);
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     *
     * @param xPosition X position of the pipe
     * @param gapSize Gap size between top and bottom pipes
     * @param speed Speed at which the pipe moves
     * @param pipeHeight Height of the pipe
     * @param pipeWidth Width of the pipe
     */
    public Pipe(int xPosition, int gapSize, int speed, int pipeHeight, int pipeWidth) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.speed = speed;
        this.pipeHeight = pipeHeight;
        this.pipeWidth = pipeWidth;
        this.hasPassedBird = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe height based on the gap size.
     */
    public void generate() {
        // Generate random height for top pipe between 50 and pipeHeight - gapSize - 50
        int maxTopHeight = pipeHeight - gapSize - 100;
        int minTopHeight = 50;
        int randomTopHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight + 1));
        
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = pipeHeight - gapSize - randomTopHeight;
        this.hasPassedBird = false;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position by subtracting the speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe has moved off the screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean hasPassedBird() {
        return hasPassedBird;
    }
    
    /**
     * Marks the pipe as having been passed by the bird.
     */
    public void markAsPassed() {
        hasPassedBird = true;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return x position of the pipe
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
     * Gets the height of the pipe.
     *
     * @return pipe height
     */
    public int getPipeHeight() {
        return pipeHeight;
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
}