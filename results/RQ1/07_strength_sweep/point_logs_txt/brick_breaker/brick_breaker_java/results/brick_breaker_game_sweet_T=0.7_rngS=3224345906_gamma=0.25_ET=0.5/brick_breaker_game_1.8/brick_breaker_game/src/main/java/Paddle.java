/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private int speed;
    
    /** Default constructor initializes the paddle with default values */
    public Paddle() {
        this.x = 350;
        this.y = 550;
        this.width = 100;
        this.height = 10;
        this.speed = 5;
    }
    
    /**
     * Move the paddle left or right based on the direction.
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move() {
        // In a real implementation, this would take input from the user
        // For now, we'll simulate continuous movement to the right
        x += speed;
        
        // Simple boundary checking - keep paddle within screen bounds
        if (x < 0) {
            x = 0;
        } else if (x > 800 - width) {
            x = 800 - width;
        }
    }
    
    /**
     * Get the x coordinate of the paddle.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the paddle.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Get the width of the paddle.
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the height of the paddle.
     * @return height
     */
    public int getHeight() {
        return height;
    }
}