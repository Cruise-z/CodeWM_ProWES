/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipes */
    private static final int PIPE_WIDTH = 60;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 400;
    
    /** The screen width for pipe generation */
    private static final int SCREEN_WIDTH = 800;
    
    /** The screen height for pipe generation */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Constructs a new Pipe object with initial position and random heights.
     */
    public Pipe() {
        this.xPosition = SCREEN_WIDTH;
        this.topPipeHeight = generateRandomHeight();
        this.bottomPipeHeight = SCREEN_HEIGHT - PIPE_GAP - this.topPipeHeight;
    }
    
    /**
     * Generates a random height for the pipe within valid bounds.
     *
     * @return a random pipe height
     */
    private double generateRandomHeight() {
        return MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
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
        return this.xPosition + PIPE_WIDTH < 0;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopPipeHeight() {
        return this.topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomPipeHeight() {
        return this.bottomPipeHeight;
    }
    
    /**
     * Gets the width of the pipes.
     *
     * @return the pipe width
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the pipe gap between top and bottom pipes.
     *
     * @return the pipe gap
     */
    public int getPipeGap() {
        return PIPE_GAP;
    }
}