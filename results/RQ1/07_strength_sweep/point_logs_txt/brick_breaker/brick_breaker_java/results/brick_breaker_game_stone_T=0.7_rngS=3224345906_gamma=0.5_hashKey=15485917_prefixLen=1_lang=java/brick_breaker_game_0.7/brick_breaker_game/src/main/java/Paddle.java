/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private double width;
    
    /** Height of the paddle */
    private double height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 8;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x      X coordinate of the paddle
     * @param y      Y coordinate of the paddle
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
    }
    
    /**
     * Gets the X coordinate of the paddle.
     * 
     * @return X coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     * 
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return Width of the paddle
     */
    public double getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return Height of the paddle
     */
    public double getHeight() {
        return this.height;
    }
    
    /**
     * Checks if the ball intersects with the paddle.
     * 
     * @param ball The ball to check intersection with
     * @return true if the ball intersects with the paddle, false otherwise
     */
    public boolean intersects(Ball ball) {
        return ball.getX() < this.x + this.width &&
               ball.getX() + ball.getSize() > this.x &&
               ball.getY() < this.y + this.height &&
               ball.getY() + ball.getSize() > this.y;
    }
}