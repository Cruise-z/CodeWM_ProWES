/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position.
 */
public class Bird {
    /** The x-coordinate of the bird's position */
    private double x;
    
    /** The y-coordinate of the bird's position */
    private double y;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The lift force applied when the bird flaps */
    private static final double LIFT = -10.0;
    
    /** The width of the bird */
    private static final int WIDTH = 30;
    
    /** The height of the bird */
    private static final int HEIGHT = 30;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird at the center of the screen.
     */
    public Bird() {
        this.x = 100;
        this.y = 250;
        this.velocity = 0;
    }
    
    /**
     * Moves the bird according to physics.
     * Applies gravity and updates position.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Applies an upward force to the bird.
     */
    public void flap() {
        velocity = LIFT;
    }
    
    /**
     * Gets the x-coordinate of the bird.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the bird.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}