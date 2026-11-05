/**
 * Represents the bird in the Flappy Bird game.
 * This class handles the bird's movement and physics.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double y;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The acceleration due to gravity */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width */
    private static final int WIDTH = 30;
    
    /** The bird's height */
    private static final int HEIGHT = 30;

    /**
     * Constructs a new Bird object at the specified position.
     *
     * @param initialY the initial y-coordinate of the bird
     */
    public Bird(double initialY) {
        this.y = initialY;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on gravity and velocity.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the bird's width.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the bird's height.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}