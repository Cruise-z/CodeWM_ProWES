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
        this.x = 250;
        this.y = 450;
        this.width = 100;
        this.height = 10;
        this.speed = 5;
    }
    
    /**
     * Moves the paddle left or right based on the direction parameter.
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Move paddle based on direction
        if (direction == -1) {
            x -= speed;
        } else if (direction == 1) {
            x += speed;
        }
        
        // Keep paddle within screen boundaries
        if (x < 0) {
            x = 0;
        } else if (x + width > 600) {
            x = 600 - width;
        }
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        move(-1);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        move(1);
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * @return height
     */
    public int getHeight() {
        return height;
    }
}