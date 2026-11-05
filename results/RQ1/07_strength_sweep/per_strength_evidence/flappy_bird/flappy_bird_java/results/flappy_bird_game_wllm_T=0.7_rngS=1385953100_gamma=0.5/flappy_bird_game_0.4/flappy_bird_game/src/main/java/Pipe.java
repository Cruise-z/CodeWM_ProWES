/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 80;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 300;
    
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 800;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Width of the pipe */
    private int width;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
    }
    
    /**
     * Moves the pipe to the left by its speed.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        // Reset x position to the right side of the screen
        this.xPosition = DEFAULT_X_POSITION;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return the gap
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
}