/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private int x;
    
    /** The y-coordinate of the ball */
    private int y;
    
    /** The width of the ball */
    private int width;
    
    /** The height of the ball */
    private int height;
    
    /** The speed of the ball in the x direction */
    private int speedX;
    
    /** The speed of the ball in the y direction */
    private int speedY;
    
    /** Default constructor initializes the ball with default values */
    public Ball() {
        this.x = 400;
        this.y = 300;
        this.width = 10;
        this.height = 10;
        this.speedX = 2;
        this.speedY = 2;
    }
    
    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param direction the direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            speedX = -speedX;
        } else if ("vertical".equals(direction)) {
            speedY = -speedY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + width > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + height > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + width > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + height > brick.getY();
        }
        return false;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}