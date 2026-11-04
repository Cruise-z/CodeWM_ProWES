/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 80;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 500;
    
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 800;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between top and bottom pipes */
    private int gapSize;
    
    /** Speed at which the pipe moves */
    private int pipeSpeed;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * Randomly determines the height of the top pipe,
     * and calculates the bottom pipe height based on the gap.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 350)
        int maxTopPipeHeight = 350;
        int minTopPipeHeight = 50;
        this.topPipeHeight = (int) (Math.random() * (maxTopPipeHeight - minTopPipeHeight) + minTopPipeHeight);
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = PIPE_HEIGHT - this.topPipeHeight - this.gapSize;
        
        // Reset the passedBird flag when generating a new pipe
        this.passedBird = false;
    }
    
    /**
     * Moves the pipe to the left by the pipe speed.
     */
    public void move() {
        this.xPosition -= this.pipeSpeed;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return The x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return The top pipe height
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return The bottom pipe height
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return this.gapSize;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     *
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean hasPassedBird() {
        return this.passedBird;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     *
     * @param passedBird true if the pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
    
    /**
     * Checks if the pipe is off the screen (to the left).
     *
     * @return true if the pipe is off the screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + PIPE_WIDTH < 0;
    }
}