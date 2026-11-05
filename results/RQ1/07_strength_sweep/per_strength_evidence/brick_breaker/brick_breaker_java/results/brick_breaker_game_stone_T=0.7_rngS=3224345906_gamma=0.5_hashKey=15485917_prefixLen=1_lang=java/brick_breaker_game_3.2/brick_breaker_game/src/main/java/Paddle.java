/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructor initializes the paddle at the specified position.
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
     * Updates the paddle's position.
     * This method can be extended to include boundary checks or other logic.
     */
    public void move() {
        // In a more complete implementation, this might handle keyboard input
        // For now, we'll leave it as a placeholder
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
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
}