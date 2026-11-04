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
        this.topPipeHeight = (int) (Math.random() * (height - gap - 100)) + 50;
        this.bottomPipeHeight = height - topPipeHeight - gap;
    }
    
    /**
     * Moves the pipes to the left.
     * Updates the x position based on the speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height.
     * This method resets the pipe to the right side with a new random height.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = (int) (Math.random() * (height - gap - 100)) + 50;
        this.bottomPipeHeight = height - topPipeHeight - gap;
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
     * Gets the width of the pipes.
     * 
     * @return width of the pipes
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     * 
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
}