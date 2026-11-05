/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position within the game.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top part of the pipe */
    private double topHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipe */
    private static final int WIDTH = 50;
    
    /** The speed at which the pipe moves leftward */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe */
    private static final int MAX_TOP_HEIGHT = 350;

    /**
     * Creates a new pipe at the specified x-coordinate.
     * The pipe's top height is randomly generated within valid bounds.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen with a random height.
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
     * Gets the height of the top part of the pipe.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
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
     * Gets the y-coordinate of the top edge of the bottom pipe.
     * This represents where the bottom pipe starts vertically.
     *
     * @return the y-coordinate of the bottom pipe's top edge
     */
    public double getBottomPipeY() {
        return topHeight + GAP;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return 400 - topHeight - GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @param screenWidth the width of the game screen
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + WIDTH < 0;
    }
}