/**
 * Paddle class represents the paddle controlled by the player.
 * This class handles the movement of the paddle within the game boundaries.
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
    
    /** Default constructor for the Paddle class. */
    public Paddle() {
        this.x = 150;  // Default x position
        this.y = 370;  // Default y position
        this.width = 100;  // Default width
        this.height = 20;  // Default height
        this.speed = 5;  // Default speed
    }
    
    /**
     * Moves the paddle based on game logic.
     * In a real implementation, this would respond to user input.
     */
    public void move() {
        // For simplicity in this basic implementation,
        // we'll just move the paddle back and forth
        // In a full implementation, this would respond to keyboard input
        if (x < 0) {
            x = 0;
        } else if (x > 300 - width) {
            x = 300 - width;
        }
    }
    
    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}