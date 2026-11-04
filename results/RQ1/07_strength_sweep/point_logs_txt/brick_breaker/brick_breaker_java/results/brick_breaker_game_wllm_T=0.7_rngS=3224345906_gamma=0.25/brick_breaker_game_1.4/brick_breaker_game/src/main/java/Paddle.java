/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private int x;
    
    /** The y-coordinate of the paddle */
    private int y;
    
    /** The width of the paddle */
    private int width;
    
    /** The height of the paddle */
    private int height;
    
    /** The speed at which the paddle moves */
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
     * Moves the paddle left.
     * The paddle cannot move outside the game boundaries.
     */
    public void moveLeft() {
        if (x > 0) {
            x -= speed;
        }
    }
    
    /**
     * Moves the paddle right.
     * The paddle cannot move outside the game boundaries.
     */
    public void moveRight() {
        if (x < 800 - width) {
            x += speed;
        }
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}