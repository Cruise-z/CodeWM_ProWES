/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x-coordinate of the pipe */
    private static final int DEFAULT_X = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Current x-coordinate of the pipe */
    private int x;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe at default position.
     * The pipe height is randomly generated to create gaps for the bird to pass through.
     */
    public Pipe() {
        this.x = DEFAULT_X;
        generate();
    }
    
    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The gap between pipes remains constant while the heights are randomized.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        this.topPipeHeight = (int) (Math.random() * 250) + 50;
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
        this.passed = false;
    }
    
    /**
     * Moves the pipe to the left by the pipe speed.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        x -= PIPE_SPEED;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-coordinate of the pipe
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getWidth() {
        return PIPE_WIDTH;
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
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}