/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and collision detection.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double x;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int GAP = 150;
    
    /** The width of the pipe. */
    private static final int WIDTH = 50;
    
    /** The speed at which the pipe moves horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;
    
    /** The pipe's hitbox for collision detection. */
    private static final int HITBOX_WIDTH = 50;
    private static final int HITBOX_HEIGHT = 500;

    /**
     * Constructs a new Pipe object at the specified x position.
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
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        x -= SPEED;
    }

    /**
     * Generates a new pipe at the right edge of the screen.
     * 
     * @param screenWidth the width of the game screen
     * @return a new Pipe object positioned at the right edge
     */
    public static Pipe generate(int screenWidth) {
        return new Pipe(screenWidth);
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
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @param screenWidth the width of the game screen
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen(int screenWidth) {
        return x + WIDTH < 0;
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