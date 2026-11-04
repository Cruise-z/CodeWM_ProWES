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
    private static final int DEFAULT_X_POSITION = 400;
    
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
     * Generates new random heights for the top and bottom pipes.
     * Ensures the pipes fit within the game window and maintain the required gap.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 350)
        this.topPipeHeight = 50 + (int)(Math.random() * 300);
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = 500 - this.topPipeHeight - PIPE_GAP;
        
        // Reset passed flag when generating new pipes
        this.passed = false;
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
    }
    
    /**
     * Gets the x-coordinate position of the pipe.
     * 
     * @return x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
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
     * Gets the height of the bottom pipe.
     * 
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Checks if the pipe has passed the bird.
     * 
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassed() {
        return this.passed;
    }
    
    /**
     * Sets the passed status of the pipe.
     * 
     * @param passed true if the pipe has passed the bird, false otherwise
     */
    public void setPassed(boolean passed) {
        this.passed = passed;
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