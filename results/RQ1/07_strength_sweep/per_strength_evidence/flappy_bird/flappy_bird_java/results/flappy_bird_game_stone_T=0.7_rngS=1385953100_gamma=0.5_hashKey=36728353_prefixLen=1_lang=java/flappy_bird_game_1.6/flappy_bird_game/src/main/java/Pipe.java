/**
 * Represents a pipe in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int GAP = 150;
    
    /** The width of the pipe. */
    private static final int WIDTH = 52;
    
    /** The speed at which the pipes move. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 300;
    
    /** The y-coordinate of the top pipe. */
    private int topPipeY;
    
    /** The y-coordinate of the bottom pipe. */
    private int bottomPipeY;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** Indicates if the pipe has passed the bird. */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe with default position and height.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.topPipeHeight = (int) (Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT) + MIN_TOP_PIPE_HEIGHT);
        this.topPipeY = 0;
        this.bottomPipeY = topPipeHeight + GAP;
        this.bottomPipeHeight = 400 - topPipeHeight - GAP;
        this.passedBird = false;
    }
    
    /**
     * Updates the pipe's position by moving it left.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates a new pipe at the given x-position.
     * 
     * @param xPosition the x-coordinate where the new pipe should be generated
     * @return a new Pipe object
     */
    public static Pipe generate(double xPosition) {
        return new Pipe(xPosition);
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
     * Gets the y-coordinate of the top pipe.
     * 
     * @return the top pipe y-coordinate
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y-coordinate of the bottom pipe.
     * 
     * @return the bottom pipe y-coordinate
     */
    public int getBottomPipeY() {
        return bottomPipeY;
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
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        this.passedBird = true;
    }
}