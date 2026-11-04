/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and position.
 */
public class Pipe {
    /** The x-coordinate of the pipe's position */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The height of the bottom pipe */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipes */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_HEIGHT = 400;

    /**
     * Constructor for the Pipe class.
     * Initializes the pipe at the right edge of the screen with random heights.
     */
    public Pipe() {
        this.x = 800; // Start off-screen to the right
        generate();
    }

    /**
     * Moves the pipe horizontally to the left.
     * Updates the pipe's x-coordinate based on its speed.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates new random pipe heights.
     * Ensures the gap remains consistent and heights are within valid bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe
        topHeight = Math.random() * (MAX_HEIGHT - MIN_HEIGHT) + MIN_HEIGHT;
        bottomHeight = 600 - topHeight - GAP; // Calculate bottom pipe height to maintain gap
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return x + WIDTH < 0;
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomHeight() {
        return bottomHeight;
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
     * Gets the gap between the top and bottom pipes.
     *
     * @return the gap
     */
    public int getGap() {
        return GAP;
    }
}