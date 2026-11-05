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
    
    /** Default height of the pipe */
    private static final int DEFAULT_HEIGHT = 300;
    
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** Height of the pipe */
    private int height;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Whether the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.height = DEFAULT_HEIGHT;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
        this.initializePipe();
    }
    
    /**
     * Initializes the pipe positions.
     * Generates random height for the top pipe and calculates positions for both pipes.
     */
    public void initializePipe() {
        // Generate a random height for the top pipe (between 50 and 250)
        int randomTopHeight = 50 + (int)(Math.random() * 200);
        
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = this.height - this.topPipeHeight - this.gap;
        
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + this.gap;
    }
    
    /**
     * Moves the pipe by updating its x position.
     * This method should be called each frame to animate the pipe's movement.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + this.width < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     *
     * @param birdXPosition the x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean checkPassed(int birdXPosition) {
        if (!this.passed && birdXPosition > this.xPosition + this.width) {
            this.passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return the y position of the top pipe
     */
    public int getTopPipeY() {
        return this.topPipeY;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return the y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getWidth() {
        return this.width;
    }
}