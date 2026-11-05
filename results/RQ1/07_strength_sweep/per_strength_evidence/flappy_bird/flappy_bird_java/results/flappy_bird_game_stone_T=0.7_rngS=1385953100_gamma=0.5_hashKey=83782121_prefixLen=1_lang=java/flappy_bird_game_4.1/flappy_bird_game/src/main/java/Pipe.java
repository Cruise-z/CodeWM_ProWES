/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double x;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The height of the bottom part of the pipe. */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final double GAP = 150.0;
    
    /** The width of the pipe. */
    private static final double WIDTH = 60.0;
    
    /** The speed at which the pipe moves horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for pipe generation. */
    private static final double MIN_HEIGHT = 50.0;
    
    /** The maximum height for pipe generation. */
    private static final double MAX_HEIGHT = 350.0;

    /**
     * Constructs a new Pipe object at the specified x position.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = generateRandomHeight();
        this.bottomHeight = 400.0 - GAP - topHeight;
    }

    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a random height for the top pipe within valid bounds.
     *
     * @return a randomly generated height for the top pipe
     */
    private double generateRandomHeight() {
        return MIN_HEIGHT + Math.random() * (MAX_HEIGHT - MIN_HEIGHT);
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
     * Gets the height of the top part of the pipe.
     *
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the height of the bottom part of the pipe.
     *
     * @return the bottom height
     */
    public double getBottomHeight() {
        return bottomHeight;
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

    /**
     * Checks if the pipe has passed the bird's position.
     *
     * @param birdX the x-coordinate of the bird
     * @return true if the pipe has passed the bird, false otherwise
     */
    public boolean hasPassedBird(double birdX) {
        return x + WIDTH < birdX;
    }
}