/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and position.
 */
public class Pipe {
    /** The x-coordinate of the pipe position */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The height of the bottom pipe */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double GAP = 150.0;
    
    /** The width of the pipes */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_HEIGHT = 400;

    /**
     * Constructor to initialize a pipe at a given x position.
     * Generates random heights for the top and bottom pipes.
     *
     * @param x the x-coordinate where the pipe should be positioned
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Moves the pipe to the left by the defined speed.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap between pipes remains consistent.
     */
    public void generate() {
        // Generate a random height for the top pipe within constraints
        this.topHeight = Math.random() * (MAX_HEIGHT - MIN_HEIGHT) + MIN_HEIGHT;
        this.bottomHeight = 600 - topHeight - GAP;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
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
}