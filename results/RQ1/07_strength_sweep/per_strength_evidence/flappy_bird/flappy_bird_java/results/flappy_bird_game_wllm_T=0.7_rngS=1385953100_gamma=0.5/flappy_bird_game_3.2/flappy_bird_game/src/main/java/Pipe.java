/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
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
    
    /** X-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Speed at which the pipe moves */
    private int speed;

    /**
     * Constructor initializes the pipe at default position.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.speed = DEFAULT_PIPE_SPEED;
    }

    /**
     * Move the pipe to the left by its speed.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        this.xPosition -= this.speed;
    }

    /**
     * Generate a new pipe with random heights.
     * The gap size remains constant while the pipe heights vary.
     * 
     * @param windowHeight The height of the game window
     */
    public void generate(int windowHeight) {
        // Generate a random height for the top pipe between 50 and (windowHeight - gapSize - 50)
        int maxTopHeight = windowHeight - DEFAULT_GAP_SIZE - 50;
        this.topPipeHeight = 50 + (int) (Math.random() * (maxTopHeight - 50));
        this.bottomPipeHeight = windowHeight - this.topPipeHeight - DEFAULT_GAP_SIZE;
        this.xPosition = DEFAULT_X_POSITION;
    }

    /**
     * Get the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }

    /**
     * Get the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }

    /**
     * Get the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }

    /**
     * Get the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Check if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + PIPE_WIDTH < 0;
    }

    /**
     * Reset the pipe position to the right side of the screen.
     */
    public void resetPosition() {
        this.xPosition = DEFAULT_X_POSITION;
    }
}