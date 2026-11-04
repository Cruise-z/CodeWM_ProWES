/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-position of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double PIPE_GAP = 150.0;
    
    /** The width of the pipes */
    private static final double PIPE_WIDTH = 80.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for pipes */
    private static final double MAX_PIPE_HEIGHT = 400.0;
    
    /** The x-position where pipes are generated */
    private static final double PIPE_SPAWN_X = 800.0;
    
    /** The x-position where pipes are removed */
    private static final double PIPE_REMOVE_X = -PIPE_WIDTH;
    
    /**
     * Constructs a new Pipe object with default position and size.
     */
    public Pipe() {
        this.xPosition = PIPE_SPAWN_X;
        generate();
    }
    
    /**
     * Moves the pipe to the left based on the pipe speed.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The pipe heights are randomly generated within valid bounds,
     * ensuring there's enough space for the bird to pass through.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.bottomPipeHeight = 600.0 - topPipeHeight - PIPE_GAP;
        
        // Reset x-position to spawn location
        this.xPosition = PIPE_SPAWN_X;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < PIPE_REMOVE_X;
    }
    
    /**
     * Gets the x-position of the pipe.
     *
     * @return the x-position of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipes.
     *
     * @return the width of the pipes
     */
    public static double getPipeWidth() {
        return PIPE_WIDTH;
    }
}