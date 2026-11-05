/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private final int gapSize;
    
    /** Speed of the pipe movement */
    private final int pipeSpeed;
    
    /** Height of the pipe */
    private final int pipeHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Top pipe height */
    private int topPipeHeight;
    
    /** Bottom pipe height */
    private int bottomPipeHeight;
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.pipeHeight = DEFAULT_PIPE_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe height accordingly.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 250)
        this.topPipeHeight = 50 + (int)(Math.random() * 200);
        this.bottomPipeHeight = pipeHeight - topPipeHeight - gapSize;
        this.passedBird = false;
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * Updates the x position based on pipe speed.
     */
    public void move() {
        xPosition -= pipeSpeed;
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
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return the pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     * 
     * @return true if pipe has passed the bird, false otherwise
     */
    public boolean hasPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the flag indicating if pipe has passed the bird.
     * 
     * @param passedBird true if pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}