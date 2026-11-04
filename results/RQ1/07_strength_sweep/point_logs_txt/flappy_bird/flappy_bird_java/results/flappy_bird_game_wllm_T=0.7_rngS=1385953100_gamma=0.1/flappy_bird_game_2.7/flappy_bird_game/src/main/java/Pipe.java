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
    /** Default y position for top pipe */
    private static final int DEFAULT_TOP_PIPE_Y = 0;
    /** Default y position for bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_Y = 400;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the pipes */
    private final int gap;
    /** Speed of the pipe movement */
    private final int speed;
    /** Width of the pipes */
    private final int width;
    /** Y position of the top pipe */
    private final int topPipeY;
    /** Y position of the bottom pipe */
    private final int bottomPipeY;
    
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
     * @param speed Speed of the pipe movement
     * @param width Width of the pipes
     * @param height Height of the pipes
     */
    public Pipe(int xPosition, int gap, int speed, int width, int height) {
        this.xPosition = xPosition;
        this.gap = gap;
        this.speed = speed;
        this.width = width;
        this.topPipeY = DEFAULT_TOP_PIPE_Y;
        this.bottomPipeY = DEFAULT_BOTTOM_PIPE_Y;
        this.topPipeHeight = height;
        this.bottomPipeHeight = height;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with a random height for the top pipe.
     * The bottom pipe height is calculated based on the gap.
     * This method ensures that the pipes stay within the game boundaries.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate bottom pipe height based on the gap and screen height
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 400 - randomTopHeight - gap;
        
        // Reset x position to the starting position
        this.xPosition = DEFAULT_X_POSITION;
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