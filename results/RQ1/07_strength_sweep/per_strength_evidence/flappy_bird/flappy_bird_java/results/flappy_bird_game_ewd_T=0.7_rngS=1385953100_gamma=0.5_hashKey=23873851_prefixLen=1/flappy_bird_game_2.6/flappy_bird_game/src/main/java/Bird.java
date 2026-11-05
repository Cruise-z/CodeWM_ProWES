/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's vertical movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;
    /** Default jump force applied when the bird flaps */
    private static final double DEFAULT_JUMP_FORCE = -8.0;
    /** Default bird radius for collision detection */
    private static final int DEFAULT_BIRD_RADIUS = 15;

    /** Current x position of the bird */
    private int x;
    /** Current y position of the bird */
    private int y;
    /** Vertical velocity of the bird */
    private double velocity;
    /** Radius of the bird for collision detection */
    private int radius;

    /**
     * Constructor initializes the bird at default position with default properties.
     */
    public Bird() {
        this.x = DEFAULT_X_POSITION;
        this.y = DEFAULT_Y_POSITION;
        this.velocity = 0.0;
        this.radius = DEFAULT_BIRD_RADIUS;
    }

    /**
     * Updates the bird's position based on its velocity and applies gravity.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += DEFAULT_GRAVITY;
        
        // Update the bird's y position based on its velocity
        y += velocity;
    }

    /**
     * Makes the bird flap upward by applying an upward force.
     */
    public void flap() {
        velocity = DEFAULT_JUMP_FORCE;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return The x coordinate of the bird
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return The y coordinate of the bird
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the bird used for collision detection.
     *
     * @return The radius of the bird
     */
    public int getRadius() {
        return radius;
    }
}