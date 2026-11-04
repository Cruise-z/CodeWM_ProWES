/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private double width;
    
    /** Height of the paddle. */
    private double height;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;

    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      X coordinate of the paddle's top-left corner
     * @param y      Y coordinate of the paddle's top-left corner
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
     * Moves the paddle horizontally. This method is called during each game update.
     * In a real implementation, this would respond to user input.
     * For this simplified version, the paddle moves continuously to the right.
     */
    public void move() {
        // Move the paddle to the right
        x += SPEED;
        
        // If the paddle goes off the right edge, wrap it around to the left
        if (x > 600 - width) {
            x = 0;
        }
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
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public double getHeight() {
        return height;
    }
}