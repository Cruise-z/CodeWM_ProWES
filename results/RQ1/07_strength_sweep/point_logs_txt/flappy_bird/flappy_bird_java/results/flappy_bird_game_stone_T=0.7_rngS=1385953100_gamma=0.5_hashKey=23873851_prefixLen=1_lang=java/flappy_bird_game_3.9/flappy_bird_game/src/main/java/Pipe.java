/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int DEFAULT_WIDTH = 60;
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 300;
    /** Default starting x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Speed of the pipe movement */
    private final int speed;
    /** Width of the pipe */
    private final int width;
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.width = DEFAULT_WIDTH;
        this.passed = false;
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     *
     * @param xPosition x position of the pipe
     * @param topPipeHeight height of the top pipe
     * @param gap gap between top and bottom pipes
     * @param speed speed of the pipe movement
     * @param width width of the pipe
     */
    public Pipe(int xPosition, int topPipeHeight, int gap, int speed, int width) {
        this.xPosition = xPosition;
        this.topPipeHeight = topPipeHeight;
        this.gap = gap;
        this.speed = speed;
        this.width = width;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the pipe's x position based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     * 
     * @param screenHeight height of the game screen
     * @return a new Pipe object with randomized top pipe height
     */
    public static Pipe generate(int screenHeight) {
        // Generate a random height for the top pipe (between 50 and screenHeight - gap - 50)
        int minHeight = 50;
        int maxHeight = screenHeight - DEFAULT_GAP - 50;
        int topPipeHeight = minHeight + (int)(Math.random() * (maxHeight - minHeight));
        
        return new Pipe(DEFAULT_X_POSITION, topPipeHeight, DEFAULT_GAP, DEFAULT_SPEED, DEFAULT_WIDTH);
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return xPosition + width < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @param birdXPosition x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean hasPassed(int birdXPosition) {
        return !passed && birdXPosition > xPosition + width;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        passed = true;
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
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the y position of the top pipe (since it starts from the top).
     *
     * @return y position of the top pipe
     */
    public int getTopPipeYPosition() {
        return 0;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return y position of the bottom pipe
     */
    public int getBottomPipeYPosition() {
        return topPipeHeight + gap;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return 600 - topPipeHeight - gap;
    }
}