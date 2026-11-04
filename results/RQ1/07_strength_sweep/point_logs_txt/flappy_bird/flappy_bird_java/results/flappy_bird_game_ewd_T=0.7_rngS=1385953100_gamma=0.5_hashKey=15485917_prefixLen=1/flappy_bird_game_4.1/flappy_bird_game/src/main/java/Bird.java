/**
 * Represents the bird in the Flappy Bird game.
 * This class handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird. */
    private double yPosition;
    
    /** The current velocity of the bird (change in y-position per frame). */
    private double velocity;
    
    /** The gravity applied to the bird each frame. */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps. */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width in pixels. */
    private static final int WIDTH = 30;
    
    /** The bird's height in pixels. */
    private static final int HEIGHT = 30;

    /**
     * Creates a new Bird instance at the initial position.
     */
    public Bird() {
        this.yPosition = 250.0;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on gravity and velocity.
     * This method should be called every frame to animate the bird.
     */
    public void move() {
        velocity += GRAVITY;
        yPosition += velocity;
    }

    /**
     * Makes the bird flap upward.
     * This should be called when the player triggers the jump action.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     * @return The y-coordinate of the bird's current position.
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Gets the current velocity of the bird.
     * @return The bird's vertical velocity.
     */
    public double getVelocity() {
        return velocity;
    }

    /**
     * Gets the width of the bird.
     * @return The bird's width in pixels.
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bird.
     * @return The bird's height in pixels.
     */
    public int getHeight() {
        return HEIGHT;
    }
}