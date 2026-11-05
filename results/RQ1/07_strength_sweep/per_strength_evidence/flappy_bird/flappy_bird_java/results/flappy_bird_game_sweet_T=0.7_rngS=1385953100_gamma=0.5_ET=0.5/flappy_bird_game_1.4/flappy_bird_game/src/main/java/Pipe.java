/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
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
    /** Gap size between top and bottom pipes */
    private int gapSize;
    /** Width of the pipe */
    private int width;
    /** Speed at which the pipe moves */
    private int speed;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Flag indicating if the pipe has been passed */
    private boolean passed;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = BOTTOM_PIPE_HEIGHT;
        this.passed = false;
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
     * This method sets up a new pipe configuration.
     */
    public void generate() {
        // Reset the passed flag when generating a new pipe
        this.passed = false;
        
        // Generate a random height for the top pipe (between 50 and 300)
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 400 - randomTopHeight - gapSize;
    }
    
    /**
     * Gets the current x position of the pipe.
     * 
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between top and bottom pipes.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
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
     * Gets the speed at which the pipe moves.
     * 
     * @return the speed
     */
    public int getSpeed() {
        return speed;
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
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}