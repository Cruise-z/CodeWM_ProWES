/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Speed at which the pipe moves */
    private int speed;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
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
        // Generate a random height for the top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        // Calculate bottom pipe height based on gap and screen height
        this.bottomPipeHeight = 600 - this.topPipeHeight - PIPE_GAP;
        // Reset x position to the right side of the screen
        this.xPosition = DEFAULT_X_POSITION;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return the x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}