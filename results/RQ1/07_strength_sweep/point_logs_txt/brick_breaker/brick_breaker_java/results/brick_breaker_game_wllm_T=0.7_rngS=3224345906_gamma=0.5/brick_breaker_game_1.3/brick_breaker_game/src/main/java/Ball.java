/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed of the ball */
    private final double speed;
    
    /** Angle of the ball's direction */
    private double angle;
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upwards
        this.angle = 0.0;
    }
    
    /** Update the ball position based on its velocity */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /** Bounce the ball off a horizontal surface (e.g., top or bottom wall) */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /** Bounce the ball off a vertical surface (e.g., side walls) */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /** Reset the ball to the center of the screen */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed;
        this.angle = 0.0;
    }
    
    /** Check if the ball intersects with another object */
    public boolean intersects(Paddle paddle) {
        // Simple rectangle intersection check
        return this.x + RADIUS > paddle.getX() && 
               this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
               this.y + RADIUS > paddle.getY() && 
               this.y - RADIUS < paddle.getY() + paddle.getHeight();
    }
    
    /** Check if the ball intersects with a brick */
    public boolean intersects(Brick brick) {
        // Simple rectangle intersection check
        return this.x + RADIUS > brick.getX() && 
               this.x - RADIUS < brick.getX() + brick.getWidth() &&
               this.y + RADIUS > brick.getY() && 
               this.y - RADIUS < brick.getY() + brick.getHeight();
    }
    
    /** Set the angle of the ball's direction */
    public void setAngle(double angle) {
        this.angle = angle;
        // Recalculate velocity based on angle and speed
        this.velocityX = speed * Math.sin(angle * Math.PI);
        this.velocityY = -speed * Math.cos(angle * Math.PI);
    }
    
    /** Get the X coordinate of the ball */
    public double getX() {
        return this.x;
    }
    
    /** Get the Y coordinate of the ball */
    public double getY() {
        return this.y;
    }
    
    /** Get the radius of the ball */
    public int getRadius() {
        return RADIUS;
    }
}