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
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= this.speed;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += this.speed;
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}