/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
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
    private static final int PADDLE_SPEED = 5;
    
    /** Default constructor initializes the paddle at the bottom center */
    public Paddle() {
        this.x = 350;  // Centered horizontally
        this.y = 550;  // Near the bottom
        this.width = 100;
        this.height = 10;
    }
    
    /** 
     * Move the paddle to the left
     */
    public void moveLeft() {
        // Prevent the paddle from moving off the left edge of the screen
        if (x > 0) {
            x -= PADDLE_SPEED;
        }
    }
    
    /** 
     * Move the paddle to the right
     */
    public void moveRight() {
        // Prevent the paddle from moving off the right edge of the screen
        if (x < 800 - width) {
            x += PADDLE_SPEED;
        }
    }
    
    /** 
     * Get the current x coordinate of the paddle
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the current y coordinate of the paddle
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Get the width of the paddle
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /** 
     * Get the height of the paddle
     * @return height
     */
    public int getHeight() {
        return height;
    }
}