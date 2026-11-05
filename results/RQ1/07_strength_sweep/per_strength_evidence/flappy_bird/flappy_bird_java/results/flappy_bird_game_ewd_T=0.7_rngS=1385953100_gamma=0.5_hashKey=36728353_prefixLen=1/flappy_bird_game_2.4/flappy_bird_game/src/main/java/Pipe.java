/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles the pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** The x-coordinate of the pipe position */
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
     * Constructor to initialize a pipe at the specified x position.
     * The pipe heights are randomly generated within valid ranges.
     *
     * @param x the x-coordinate where the pipe will be positioned
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap between pipes remains constant.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topHeight = Math.random() * (MAX_HEIGHT - MIN_HEIGHT) + MIN_HEIGHT;
        // Calculate the bottom pipe height based on the gap and screen height
        this.bottomHeight = 600 - topHeight - GAP;
    }

    /**
     * Moves the pipe horizontally to the left.
     * Updates the x-coordinate based on the speed.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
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
     * @return the height of the top pipe
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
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