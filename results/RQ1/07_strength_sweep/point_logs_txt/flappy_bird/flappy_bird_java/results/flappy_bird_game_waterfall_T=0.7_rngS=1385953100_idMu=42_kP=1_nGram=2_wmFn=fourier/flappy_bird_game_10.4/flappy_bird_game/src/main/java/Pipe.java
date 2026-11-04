/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move leftward */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + this.gap;
        this.passed = false;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the top pipe height and gap.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 600 - this.topPipeHeight - this.gap;
        
        // Update positions
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + this.gap;
    }
    
    /**
     * Moves the pipe by updating its x position.
     * Pipes move leftward at a constant speed.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Checks if the pipe has moved off-screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + this.width < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @param birdXPosition x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed(int birdXPosition) {
        if (!this.passed && birdXPosition > this.xPosition + this.width) {
            this.passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return y position of the top pipe
     */
    public int getTopPipeY() {
        return this.topPipeY;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }
}