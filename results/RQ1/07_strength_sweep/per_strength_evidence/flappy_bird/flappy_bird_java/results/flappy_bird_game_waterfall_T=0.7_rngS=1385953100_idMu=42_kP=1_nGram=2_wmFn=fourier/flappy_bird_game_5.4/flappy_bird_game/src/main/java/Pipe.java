/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Flag indicating whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + this.gap;
        this.passed = false;
    }
    
    /**
     * Moves the pipe leftward based on its speed.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is automatically calculated based on the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate the y position of the top pipe (at the top of the screen)
        this.topPipeY = 0;
        
        // Calculate the y position of the bottom pipe
        this.bottomPipeY = this.topPipeHeight + this.gap;
        
        // Reset the passed flag when generating a new pipe
        this.passed = false;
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
     * Gets the gap between top and bottom pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return this.gap;
    }
    
    /**
     * Gets the speed of pipe movement.
     *
     * @return speed of pipe movement
     */
    public int getSpeed() {
        return this.speed;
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
     * Gets the x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return this.xPosition;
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
     * Gets the y position of the bottom pipe.
     *
     * @return y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}