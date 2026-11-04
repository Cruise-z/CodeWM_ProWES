/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe */
    private static final int MAX_PIPE_HEIGHT = 350;
    
    /** The y-coordinate of the top pipe */
    private double topPipeY;
    
    /** The y-coordinate of the bottom pipe */
    private double bottomPipeY;
    
    /** The height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Indicates if the pipe has passed the bird for scoring */
    private boolean passedBird;
    
    /**
     * Constructor initializes a pipe at the specified x-position
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Generates a new pipe with random height
     */
    public void generate() {
        // Generate a random height for the top pipe between min and max
        this.topPipeHeight = MIN_PIPE_HEIGHT + 
            (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the y-coordinates for both pipes
        this.topPipeY = 0;
        this.bottomPipeY = this.topPipeHeight + PIPE_GAP;
        this.bottomPipeHeight = 400 - this.topPipeHeight - PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it to the left
     * This method should be called each frame to animate the pipes
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
    }
    
    /**
     * Gets the x-coordinate of the pipe
     * 
     * @return the x-position of the pipe
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe
     * 
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the y-coordinate of the top pipe
     * 
     * @return the y-coordinate of the top pipe
     */
    public double getTopPipeY() {
        return this.topPipeY;
    }
    
    /**
     * Gets the height of the bottom pipe
     * 
     * @return the height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the y-coordinate of the bottom pipe
     * 
     * @return the y-coordinate of the bottom pipe
     */
    public double getBottomPipeY() {
        return this.bottomPipeY;
    }
    
    /**
     * Gets the width of the pipes
     * 
     * @return the width of the pipes
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the pipe has passed the bird for scoring purposes
     * 
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean isPassedBird() {
        return this.passedBird;
    }
    
    /**
     * Sets whether the pipe has passed the bird
     * 
     * @param passedBird true if the pipe has passed the bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}