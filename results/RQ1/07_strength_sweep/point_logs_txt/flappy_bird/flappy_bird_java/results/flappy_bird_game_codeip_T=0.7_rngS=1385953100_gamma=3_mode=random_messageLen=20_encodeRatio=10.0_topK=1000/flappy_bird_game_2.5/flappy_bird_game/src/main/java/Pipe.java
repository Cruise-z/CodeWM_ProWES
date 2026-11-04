/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** The x-position of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private int topPipeHeight;
    
    /** The height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 400;
    
    /** The initial x-position of the pipe */
    private static final double INITIAL_X_POSITION = 800.0;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe at the right edge of the screen with random heights.
     */
    public Pipe() {
        this.xPosition = INITIAL_X_POSITION;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random pipe heights for the top and bottom pipes.
     * Ensures the pipes fit within the screen boundaries and maintain the required gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        int randomHeight = (int) (Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT) + MIN_PIPE_HEIGHT);
        
        // Set the heights for both pipes
        this.topPipeHeight = randomHeight;
        this.bottomPipeHeight = 600 - PIPE_GAP - randomHeight;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the current x-position of the pipe.
     *
     * @return the x-position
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
     * Gets the width of the pipes.
     *
     * @return the pipe width
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the pipe gap
     */
    public static int getPipeGap() {
        return PIPE_GAP;
    }
}