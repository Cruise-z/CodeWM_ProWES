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
     * Constructs a new Pipe object at the specified x-coordinate.
     * Generates random heights for the top and bottom pipes.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures that the gap between pipes remains consistent and
     * that pipes don't go off-screen.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topHeight = MIN_HEIGHT + Math.random() * (MAX_HEIGHT - MIN_HEIGHT);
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
     * @return the bottom pipe height
     */
    public double getBottomHeight() {
        return 400 - topHeight - GAP;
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