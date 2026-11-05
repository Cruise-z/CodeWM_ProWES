/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;

    /**
     * Constructor for the Paddle class.
     * 
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle.
     * This method would typically be called every frame to update the paddle's position.
     * For this implementation, it just returns as movement is handled externally.
     */
    public void move() {
        // Movement logic would go here in a full implementation
        // For now, it's a placeholder
    }

    /**
     * Gets the X coordinate of the paddle.
     * 
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     * 
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     * 
     * @return Width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     * 
     * @return Height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}