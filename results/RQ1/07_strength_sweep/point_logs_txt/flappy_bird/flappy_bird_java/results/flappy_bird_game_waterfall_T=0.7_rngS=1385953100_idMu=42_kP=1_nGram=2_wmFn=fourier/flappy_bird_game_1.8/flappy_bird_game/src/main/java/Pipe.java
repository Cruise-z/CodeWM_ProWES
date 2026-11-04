/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 800;
    
    /** X-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Indicates if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at its default position.
     * Generates random heights for the pipes.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
        generate();
    }
    
    /**
     * Moves the pipe leftward based on the pipe speed.
     * This method should be called each frame to update the pipe's position.
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * The total height of both pipes plus the gap should fit within the game window.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 350)
        this.topPipeHeight = 50 + (int)(Math.random() * 300);
        this.bottomPipeHeight = 600 - this.topPipeHeight - PIPE_GAP;
        this.passed = false;
    }
    
    /**
     * Gets the current x-coordinate position of the pipe.
     *
     * @return the x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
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
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Marks the pipe as passed.
     */
    public void markAsPassed() {
        this.passed = true;
    }
    
    /**
     * Checks if the pipe is off-screen (moved completely to the left).
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + PIPE_WIDTH < 0;
    }
}