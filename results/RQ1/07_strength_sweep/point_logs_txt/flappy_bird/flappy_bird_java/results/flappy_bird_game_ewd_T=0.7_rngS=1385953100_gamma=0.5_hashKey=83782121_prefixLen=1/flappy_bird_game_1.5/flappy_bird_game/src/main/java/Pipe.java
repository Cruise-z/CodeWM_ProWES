/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position within the game.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipe */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final int MIN_HEIGHT = 50;
    
    /** The maximum height for a pipe */
    private static final int MAX_HEIGHT = 350;

    /**
     * Creates a new pipe at the specified x-coordinate.
     * The pipe height is randomly generated within valid bounds.
     * 
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_HEIGHT + Math.random() * (MAX_HEIGHT - MIN_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen.
     * 
     * @param screenWidth the width of the game screen
     * @return a new Pipe instance positioned at the right edge
     */
    public static Pipe generate(int screenWidth) {
        return new Pipe(screenWidth);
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
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return the gap size
     */
    public int getGap() {
        return GAP;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth the width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + WIDTH < 0;
    }
}