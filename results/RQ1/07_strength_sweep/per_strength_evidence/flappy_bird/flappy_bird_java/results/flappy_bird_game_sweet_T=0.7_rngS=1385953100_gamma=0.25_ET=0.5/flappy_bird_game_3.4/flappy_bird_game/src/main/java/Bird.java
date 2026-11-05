/**
 * Represents the bird in the Flappy Bird game.
 * This class handles the bird's movement and position.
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
    
    /** Default jump force applied when bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;

    /**
     * Constructs a new Bird with default position and velocity.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Updates the bird's position based on its velocity and gravity.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        yPosition += velocity;
    }

    /**
     * Makes the bird flap, which applies an upward force to the bird.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return the y position
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return the velocity
     */
    public int getVelocity() {
        return velocity;
    }
}