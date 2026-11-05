/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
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
    
    /** X-coordinate position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed at which the pipe moves */
    private int pipeSpeed;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor initializes the pipe at default position.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.passedBird = false;
    }
    
    /**
     * Constructor that allows custom initialization of pipe properties.
     *
     * @param xPosition X-coordinate position of the pipe
     * @param gapSize Gap size between top and bottom pipes
     * @param pipeSpeed Speed at which the pipe moves
     * @param topPipeHeight Height of the top pipe
     * @param bottomPipeHeight Height of the bottom pipe
     */
    public Pipe(int xPosition, int gapSize, int pipeSpeed, int topPipeHeight, int bottomPipeHeight) {
        this.xPosition = xPosition;
        this.gapSize = gapSize;
        this.pipeSpeed = pipeSpeed;
        this.topPipeHeight = topPipeHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.passedBird = false;
    }
    
    /**
     * Moves the pipe by updating its x-position based on pipe speed.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Generates a new pipe with random height values while maintaining the gap size.
     * This method updates the top and bottom pipe heights randomly.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate the bottom pipe height to maintain the gap
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = 500 - randomTopHeight - gapSize;
        
        // Reset the passedBird flag when generating a new pipe
        this.passedBird = false;
    }
    
    /**
     * Gets the current x-coordinate position of the pipe.
     *
     * @return x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the speed at which the pipe moves.
     *
     * @return pipe speed
     */
    public int getPipeSpeed() {
        return pipeSpeed;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     *
     * @return true if pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     *
     * @param passedBird true if pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}