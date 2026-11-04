/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Current x-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Speed at which the pipe moves */
    private int speed;
    
    /** Gap between the top and bottom pipes */
    private int gapSize;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at default position with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.speed = DEFAULT_PIPE_SPEED;
        this.gapSize = DEFAULT_GAP_SIZE;
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap size and screen height.
     * 
     * @param screenHeight The height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random height for the top pipe between 50 and screenHeight - gapSize - 50
        this.topPipeHeight = 50 + (int)(Math.random() * (screenHeight - this.gapSize - 100));
        this.bottomPipeHeight = screenHeight - this.topPipeHeight - this.gapSize;
        this.xPosition = DEFAULT_X_POSITION;
    }
    
    /**
     * Gets the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + PIPE_WIDTH < 0;
    }
}