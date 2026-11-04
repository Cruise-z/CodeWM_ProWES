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
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     * @param speed  speed of the paddle movement
     */
    public Paddle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }
    
    /**
     * Moves the paddle based on its current speed.
     * This method would typically be called in the game loop.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll leave it empty as the movement logic is handled elsewhere
        // or would be implemented with keyboard input handling
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the paddle.
     * 
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the paddle.
     * 
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the speed of the paddle.
     * 
     * @return speed
     */
    public int getSpeed() {
        return speed;
    }
}