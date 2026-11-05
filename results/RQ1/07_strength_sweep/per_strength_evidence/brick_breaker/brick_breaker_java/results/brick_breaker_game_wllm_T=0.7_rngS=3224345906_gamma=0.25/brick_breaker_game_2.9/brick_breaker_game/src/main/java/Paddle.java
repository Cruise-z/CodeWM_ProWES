/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private static final int WIDTH = 100;
    
    /** The height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** The speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructs a new Paddle object with default position.
     */
    public Paddle() {
        // Initialize paddle at the bottom center of the screen
        this.x = 350; // Default x position (centered)
        this.y = 550; // Default y position (bottom of screen)
    }

    /**
     * Moves the paddle left or right based on user input.
     * This method updates the paddle's x-coordinate.
     */
    public void move() {
        // In a full implementation, this would respond to input events
        // For now, we'll simulate continuous movement
        // In a real game, this would be called with actual input handling
        
        // Example of how it might be used with input:
        // if (leftKeyPressed) {
        //     this.x -= SPEED;
        // } else if (rightKeyPressed) {
        //     this.x += SPEED;
        // }
        
        // Ensure paddle doesn't go off-screen
        // Left boundary
        if (this.x < 0) {
            this.x = 0;
        }
        // Right boundary
        if (this.x > 800 - WIDTH) {
            this.x = 800 - WIDTH;
        }
    }

    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}