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
     * @param x Initial x coordinate
     * @param y Initial y coordinate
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
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        y += velocity;
    }
    
    /**
     * Makes the bird flap, which changes its velocity upward.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x coordinate of the bird.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bird.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return velocity
     */
    public int getVelocity() {
        return velocity;
    }
}