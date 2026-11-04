/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int DEFAULT_WIDTH = 50;
    /** Default height of the pipes */
    private static final int DEFAULT_HEIGHT = 300;
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Current x position of the pipe */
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
     * Constructor for Pipe class with default values.
     */
    public Pipe() {
        this(DEFAULT_X_POSITION, DEFAULT_GAP, DEFAULT_SPEED, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     * 
     * @param xPosition Initial x position of the pipe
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
     * Generates new random pipe heights.
     * The total height of both pipes plus the gap should fit within the screen.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and (screen height - gap - 50)
        // Assuming screen height is 600 for this calculation
        int maxHeight = 600 - gap - 50;
        this.topPipeHeight = 50 + (int)(Math.random() * (maxHeight - 50));
        this.bottomPipeHeight = 600 - topPipeHeight - gap;
        this.passed = false;
    }
    
    /**
     * Moves the pipes to the left.
     * Updates the x position based on the pipe speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off-screen.
     * 
     * @return true if pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Gets the current x position of the pipe.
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
     * Gets the height of the bottom pipe.
     * 
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap between the pipes.
     * 
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Gets the width of the pipes.
     * 
     * @return width of the pipes
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the flag indicating if pipe has been passed.
     * 
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the flag indicating if pipe has been passed.
     * 
     * @param passed true if pipe has been passed, false otherwise
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}