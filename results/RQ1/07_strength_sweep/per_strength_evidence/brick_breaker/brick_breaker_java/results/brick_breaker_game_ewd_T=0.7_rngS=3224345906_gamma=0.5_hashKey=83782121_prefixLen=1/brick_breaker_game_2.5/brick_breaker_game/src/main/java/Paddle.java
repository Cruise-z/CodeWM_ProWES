/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private int x;
    
    /** The y-coordinate of the paddle's position. */
    private int y;
    
    /** The width of the paddle. */
    private int width;
    
    /** The height of the paddle. */
    private int height;
    
    /** The speed at which the paddle moves. */
    private int speed;
    
    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.x = 150;      // Default x position
        this.y = 350;      // Default y position
        this.width = 100;  // Default width
        this.height = 20;  // Default height
        this.speed = 5;    // Default speed
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * This method updates the paddle's x-coordinate to simulate movement.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll just move it slightly to demonstrate the concept
        this.x += speed;
        
        // Keep the paddle within the game boundaries
        if (this.x < 0) {
            this.x = 0;
        }
        if (this.x > 300) { // Assuming game width is 400, paddle width is 100
            this.x = 300;
        }
    }
    
    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return this.height;
    }
}