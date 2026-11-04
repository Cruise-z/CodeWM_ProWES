/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int DEFAULT_WIDTH = 60;
    /** Default height of the pipes */
    private static final int DEFAULT_HEIGHT = 300;
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Speed of pipe movement */
    private final int speed;
    /** Width of the pipes */
    private final int width;
    /** Height of the pipes */
    private final int height;
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP, DEFAULT_SPEED, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor to initialize the pipe with custom values.
     *
     * @param xPosition Initial x position
     * @param gap Gap between top and bottom pipes
     * @param speed Speed of pipe movement
     * @param width Width of the pipes
     * @param height Height of the pipes
     */
    public Pipe(int xPosition, int gap, int speed, int width, int height) {
        this.xPosition = xPosition;
        this.gap = gap;
        this.speed = speed;
        this.width = width;
        this.height = height;
        this.passed = false;
        generate();
    }
    
    /**
     * Generate new random pipe heights.
     * The top pipe height is randomly generated between 50 and 250.
     * The bottom pipe height is calculated to maintain the gap.
     */
    public void generate() {
        // Randomly generate top pipe height between 50 and 250
        this.topPipeHeight = 50 + (int)(Math.random() * 200);
        // Bottom pipe height is calculated to maintain the gap
        this.bottomPipeHeight = height - topPipeHeight - gap;
        // Reset passed flag when generating new pipes
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Check if the pipe has moved off the screen.
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Check if the bird has passed the pipe.
     *
     * @param birdXPosition X position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean hasPassed(int birdXPosition) {
        if (!passed && birdXPosition > xPosition + width) {
            passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Get the x position of the pipe.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the width of the pipes.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the gap between the pipes.
     *
     * @return gap
     */
    public int getGap() {
        return gap;
    }
}