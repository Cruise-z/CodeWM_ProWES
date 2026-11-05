/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    /** Default height of the pipes */
    private static final int PIPE_HEIGHT = 300;
    /** Default starting x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** X position of the pipe */
    private int x;
    /** Y position of the top pipe */
    private int topPipeY;
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Speed of the pipe movement */
    private final int speed;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Height of the pipe */
    private final int pipeHeight;
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default properties and random top pipe height.
     */
    public Pipe() {
        this.x = DEFAULT_X_POSITION;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.pipeWidth = PIPE_WIDTH;
        this.pipeHeight = PIPE_HEIGHT;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates a new pipe with a random top pipe height.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int maxTopPipeHeight = 300;
        int minTopPipeHeight = 50;
        int randomTopPipeHeight = minTopPipeHeight + (int)(Math.random() * (maxTopPipeHeight - minTopPipeHeight));
        
        // Set positions for top and bottom pipes
        this.topPipeY = randomTopPipeHeight - pipeHeight;
        this.bottomPipeY = randomTopPipeHeight + gap;
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        x -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return x + pipeWidth < 0;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return The x coordinate of the pipe
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return The y coordinate of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return The y coordinate of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Gets the height of the pipe.
     *
     * @return The height of the pipe
     */
    public int getPipeHeight() {
        return pipeHeight;
    }
    
    /**
     * Checks if the bird has passed this pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        passed = true;
    }
}