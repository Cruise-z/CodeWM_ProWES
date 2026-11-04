/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The gap between the top and bottom pipes */
    private static final double GAP = 150.0;
    
    /** The width of the pipe */
    private static final int WIDTH = 52;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe */
    private static final double MIN_TOP_HEIGHT = 50.0;
    
    /** The maximum height for the top pipe */
    private static final double MAX_TOP_HEIGHT = 350.0;
    
    /** The pipe's hitbox for collision detection */
    private static final int HITBOX_WIDTH = 52;
    private static final int HITBOX_HEIGHT = 320;

    /**
     * Constructs a new Pipe object at the specified x position.
     * The pipe will have a random height for the top section.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen with a random height.
     * 
     * @param screenWidth the width of the game screen
     */
    public void generate(int screenWidth) {
        this.x = screenWidth;
        this.topHeight = MIN_TOP_HEIGHT + Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT);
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
     * @return the top height
     */
    public double getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the gap between the top and bottom pipes.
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
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the hitbox width for collision detection.
     *
     * @return the hitbox width
     */
    public int getHitboxWidth() {
        return HITBOX_WIDTH;
    }

    /**
     * Gets the hitbox height for collision detection.
     *
     * @return the hitbox height
     */
    public int getHitboxHeight() {
        return HITBOX_HEIGHT;
    }
}