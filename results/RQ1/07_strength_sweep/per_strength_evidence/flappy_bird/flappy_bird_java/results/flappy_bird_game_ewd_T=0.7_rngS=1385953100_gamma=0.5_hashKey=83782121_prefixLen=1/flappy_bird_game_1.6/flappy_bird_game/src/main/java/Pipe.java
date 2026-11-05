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
     * The pipe's top height is randomly generated within valid bounds.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_HEIGHT + Math.random() * (MAX_HEIGHT - MIN_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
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
     * Gets the gap between the top and bottom pipes.
     *
     * @return the gap
     */
    public int getGap() {
        return GAP;
    }

    /**
     * Gets the y-coordinate of the top edge of the bottom pipe.
     * This is calculated based on the top pipe height and the gap.
     *
     * @return the y-coordinate of the bottom pipe's top edge
     */
    public double getBottomPipeTopY() {
        return topHeight + GAP;
    }

    /**
     * Gets the height of the bottom pipe.
     * This is calculated based on the screen height, top pipe height, and gap.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return 400 - topHeight - GAP;
    }
}