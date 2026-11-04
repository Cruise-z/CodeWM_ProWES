/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * It handles the generation, movement, and positioning of pipes.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double PIPE_GAP = 150.0;
    
    /** The width of the pipes */
    private static final double PIPE_WIDTH = 50.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipe generation */
    private static final double MIN_PIPE_HEIGHT = 50.0;
    
    /** The maximum height for pipe generation */
    private static final double MAX_PIPE_HEIGHT = 300.0;
    
    /** The x-position where pipes are generated */
    private static final double PIPE_SPAWN_X = 600.0;
    
    /** The x-position where pipes are considered off-screen */
    private static final double PIPE_OFFSCREEN_X = -PIPE_WIDTH;
    
    /**
     * Constructs a new Pipe object with default starting position.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.generate();
    }
    
    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The gap between pipes remains constant while heights vary.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height based on the top pipe height and gap
        this.bottomPipeHeight = 400.0 - this.topPipeHeight - PIPE_GAP;
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     * This method should be called every frame to animate the pipes.
     */
    public void move() {
        this.xPosition -= PIPE_SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition < PIPE_OFFSCREEN_X;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     * 
     * @return the x-coordinate of the pipe
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return the height of the top pipe
     */
    public double getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipes.
     * 
     * @return the width of the pipes
     */
    public double getWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between the top and bottom pipes.
     * 
     * @return the pipe gap
     */
    public double getPipeGap() {
        return PIPE_GAP;
    }
}