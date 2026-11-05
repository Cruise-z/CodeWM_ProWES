/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** Default x-coordinate of the bird */
    private static final int DEFAULT_X = 100;
    
    /** Default y-coordinate of the bird */
    private static final int DEFAULT_Y = 250;
    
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
     * Constructor for Bird class.
     * Initializes the bird at default position.
     */
    public Bird() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Constructor for Bird class with custom initial position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird according to its current velocity and gravity.
     * This method should be called each frame to update the bird's position.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        y += velocity;
    }
    
    /**
     * Makes the bird flap, applying an upward force.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        // Reset velocity to jump force when flapping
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