/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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
    
    /** Speed at which the paddle moves */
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
     * @param direction Direction to move ('left' or 'right')
     */
    public void move() {
        // In a real implementation, this would take input to move the paddle
        // For now, we'll simulate continuous movement
        // Left boundary check
        if (x <= 0) {
            x = 0;
        }
        // Right boundary check
        else if (x >= 800 - width) {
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