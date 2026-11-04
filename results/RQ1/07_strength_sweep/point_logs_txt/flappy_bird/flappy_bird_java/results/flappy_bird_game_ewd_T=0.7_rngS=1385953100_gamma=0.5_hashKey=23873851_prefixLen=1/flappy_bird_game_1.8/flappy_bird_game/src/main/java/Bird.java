/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity applied to the bird */
    private static final int GRAVITY = 1;
    
    /** Default jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** X coordinate of the bird */
    private int x;
    
    /** Y coordinate of the bird */
    private int y;
    
    /** Velocity of the bird */
    private int velocity;
    
    /**
     * Constructor to initialize the bird at default position.
     */
    public Bird() {
        this.x = DEFAULT_X_POSITION;
        this.y = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Constructor to initialize the bird at specified position.
     *
     * @param x Initial x position
     * @param y Initial y position
     */
    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird according to its current velocity and applies gravity.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }
    
    /**
     * Makes the bird flap upward by applying jump force.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return The x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return The y position
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y position of the bird.
     *
     * @param y The new y position
     */
    public void setY(int y) {
        this.y = y;
    }
}