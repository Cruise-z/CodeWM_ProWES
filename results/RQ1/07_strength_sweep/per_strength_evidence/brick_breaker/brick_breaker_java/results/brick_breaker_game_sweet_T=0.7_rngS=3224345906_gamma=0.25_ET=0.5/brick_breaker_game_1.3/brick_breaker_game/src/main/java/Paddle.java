/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private double x;
    
    /** The y-coordinate of the paddle */
    private double y;
    
    /** The width of the paddle */
    private static final int WIDTH = 100;
    
    /** The height of the paddle */
    private static final int HEIGHT = 20;
    
    /** The speed at which the paddle moves */
    private static final int SPEED = 5;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Checks if the ball intersects with the paddle.
     *
     * @param ball the ball to check intersection with
     * @return true if there is an intersection, false otherwise
     */
    public boolean intersects(Ball ball) {
        return ball.getX() + ball.getRadius() > this.x &&
               ball.getX() - ball.getRadius() < this.x + WIDTH &&
               ball.getY() + ball.getRadius() > this.y &&
               ball.getY() - ball.getRadius() < this.y + HEIGHT;
    }
}