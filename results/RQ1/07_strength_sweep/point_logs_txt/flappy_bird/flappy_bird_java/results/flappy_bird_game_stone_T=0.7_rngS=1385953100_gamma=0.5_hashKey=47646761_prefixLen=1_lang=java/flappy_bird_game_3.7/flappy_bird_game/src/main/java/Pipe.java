/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top part of the pipe */
    private double topHeight;
    
    /** The gap between the top and bottom parts of the pipe */
    private static final double GAP = 150.0;
    
    /** The width of the pipe */
    private static final double WIDTH = 60.0;
    
    /** The speed at which the pipe moves horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final double MIN_TOP_HEIGHT = 50.0;
    
    /** The maximum height for the top pipe */
    private static final double MAX_TOP_HEIGHT = 350.0;
    
    /** The initial x-position of the pipe */
    private static final double INITIAL_X = 500.0;
    
    /**
     * Constructs a new Pipe object at the initial position with a random top height.
     */
    public Pipe() {
        this.x = INITIAL_X;
        this.topHeight = Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT) + MIN_TOP_HEIGHT;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }
    
    /**
     * Generates a new pipe with a random top height at the initial x-position.
     */
    public void generate() {
        this.x = INITIAL_X;
        this.topHeight = Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT) + MIN_TOP_HEIGHT;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the height of the top part of the pipe.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the gap between the top and bottom parts of the pipe.
     *
     * @return the gap
     */
    public double getGap() {
        return GAP;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the width
     */
    public double getWidth() {
        return WIDTH;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + WIDTH < 0;
    }
}