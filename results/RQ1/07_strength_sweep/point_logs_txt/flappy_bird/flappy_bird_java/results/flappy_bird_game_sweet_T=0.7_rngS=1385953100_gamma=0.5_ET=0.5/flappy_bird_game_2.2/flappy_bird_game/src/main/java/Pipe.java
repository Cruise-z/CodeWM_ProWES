/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipes */
    private int gapSize;
    /** Width of the pipe */
    private int width;
    /** Speed of the pipe movement */
    private int speed;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.passedBird = false;
        this.topPipeHeight = calculateTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called every frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generates a new pipe with random height for the gap.
     * This method resets the pipe to the right side of the screen
     * and calculates new heights for the top and bottom pipes.
     */
    public void generate() {
        this.xPosition = DEFAULT_X_POSITION;
        this.passedBird = false;
        this.topPipeHeight = calculateTopPipeHeight();
        this.bottomPipeHeight = calculateBottomPipeHeight();
    }
    
    /**
     * Calculates the height of the top pipe based on a random value.
     * 
     * @return The height of the top pipe
     */
    private int calculateTopPipeHeight() {
        // Random height between 50 and 300 pixels
        return 50 + (int)(Math.random() * 250);
    }
    
    /**
     * Calculates the height of the bottom pipe based on the top pipe height
     * and the gap size.
     * 
     * @return The height of the bottom pipe
     */
    private int calculateBottomPipeHeight() {
        // Bottom pipe height is determined by screen height minus top pipe height minus gap size
        return 400 - topPipeHeight - gapSize;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @return true if the pipe has moved off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Gets the current x position of the pipe.
     * 
     * @return The x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between the top and bottom pipes.
     * 
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return The width of the pipe
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the flag indicating if the pipe has passed the bird.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     * 
     * @param passedBird true if the pipe has been passed, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}