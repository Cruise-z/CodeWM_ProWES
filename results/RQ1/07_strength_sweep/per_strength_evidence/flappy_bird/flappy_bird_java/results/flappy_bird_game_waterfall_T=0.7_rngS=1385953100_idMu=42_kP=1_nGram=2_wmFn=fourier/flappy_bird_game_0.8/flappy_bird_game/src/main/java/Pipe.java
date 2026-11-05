/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The gap size between top and bottom pipes. */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 52;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Indicates if the pipe has passed the bird for scoring. */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe at the specified x-position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The gap remains constant but the pipe heights vary randomly.
     */
    public void generate() {
        // Generate random height for top pipe (between 50 and 300)
        this.topPipeHeight = (int) (Math.random() * 250) + 50;
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     * 
     * @return the x-coordinate
     */
    public double getXPosition() {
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
    public int getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has passed the bird for scoring purposes.
     * 
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Marks the pipe as having passed the bird.
     */
    public void markAsPassed() {
        this.passedBird = true;
    }
}