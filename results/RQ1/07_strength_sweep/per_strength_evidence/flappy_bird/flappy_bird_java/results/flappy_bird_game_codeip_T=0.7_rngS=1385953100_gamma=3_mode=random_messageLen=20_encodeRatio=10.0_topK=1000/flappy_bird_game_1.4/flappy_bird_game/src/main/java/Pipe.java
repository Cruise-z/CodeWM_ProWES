/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default speed at which pipes move left */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** X coordinate of the pipe */
    private int x;
    
    /** Y coordinate of the top pipe */
    private int topPipeY;
    
    /** Y coordinate of the bottom pipe */
    private int bottomPipeY;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes a pipe at the specified x position with random height.
     *
     * @param x initial x coordinate
     */
    public Pipe(int x) {
        this.x = x;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates new pipe heights and positions.
     * This creates a new set of pipes with a random gap position.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 250
        int topPipeRandomHeight = 50 + (int)(Math.random() * 200);
        
        // Set the top pipe properties
        this.topPipeY = 0;
        this.topPipeHeight = topPipeRandomHeight;
        
        // Set the bottom pipe properties
        this.bottomPipeY = topPipeRandomHeight + PIPE_GAP;
        this.bottomPipeHeight = PIPE_HEIGHT - (topPipeRandomHeight + PIPE_GAP);
    }
    
    /**
     * Moves the pipe to the left by the pipe speed.
     * This should be called each frame to update the pipe's position.
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Gets the x coordinate of the pipe.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the top pipe.
     *
     * @return top pipe y coordinate
     */
    public int getTopPipeY() {
        return topPipeY;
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
     * Gets the y coordinate of the bottom pipe.
     *
     * @return bottom pipe y coordinate
     */
    public int getBottomPipeY() {
        return bottomPipeY;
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
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed flag to indicate the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
    
    /**
     * Checks if the pipe is off-screen (to the left).
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + PIPE_WIDTH < 0;
    }
}