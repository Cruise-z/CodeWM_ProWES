/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Speed of the ball */
    private final double speed;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (angle) for the ball
        double angle = Math.random() * Math.PI / 2 + Math.PI / 4; // 45 to 135 degrees
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle); // Negative because Y increases downward
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Reverses the X component of the ball's velocity.
     */
    public void reverseX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Reverses the Y component of the ball's velocity.
     */
    public void reverseY() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Bounces the ball off a surface at the given angle.
     *
     * @param angle the angle of bounce in radians
     */
    public void bounce(double angle) {
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle);
    }

    /**
     * Resets the ball to the center of the screen.
     *
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with a new random angle
        double angle = Math.random() * Math.PI / 2 + Math.PI / 4; // 45 to 135 degrees
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle);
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
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + SIZE > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + SIZE > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + SIZE > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + SIZE > brick.getY();
        }
        return false;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}