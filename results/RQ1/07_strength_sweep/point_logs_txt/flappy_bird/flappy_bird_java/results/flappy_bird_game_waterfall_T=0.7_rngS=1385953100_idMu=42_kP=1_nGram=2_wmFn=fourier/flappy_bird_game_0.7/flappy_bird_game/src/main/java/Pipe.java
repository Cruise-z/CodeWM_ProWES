/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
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
    
    /** Current x position of the pipe */
    private int xPosition;
    
    /** Gap position of the pipe (top pipe height) */
    private int gapPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Whether the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapPosition = 150; // Default gap position
        this.topPipeHeight = this.gapPosition;
        this.bottomPipeHeight = 400 - this.gapPosition - DEFAULT_GAP_SIZE;
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new pipe with random gap position.
     */
    public void generate() {
        // Generate a random gap position between 50 and 300
        this.gapPosition = 50 + (int)(Math.random() * 250);
        this.topPipeHeight = this.gapPosition;
        this.bottomPipeHeight = 400 - this.gapPosition - DEFAULT_GAP_SIZE;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the gap position of the pipe.
     *
     * @return the gap position
     */
    public int getGapPosition() {
        return this.gapPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        this.passed = true;
    }
}