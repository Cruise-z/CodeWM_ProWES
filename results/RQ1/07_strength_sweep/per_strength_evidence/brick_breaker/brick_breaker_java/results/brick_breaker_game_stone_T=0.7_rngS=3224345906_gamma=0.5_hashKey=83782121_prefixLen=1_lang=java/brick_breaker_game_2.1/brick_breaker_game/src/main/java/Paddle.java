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
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle based on its current position and speed.
     * This method would typically be called in the game loop.
     */
    public void move() {
        // In a full implementation, this would check for input
        // and move the paddle accordingly
        // For now, we'll leave it as a placeholder
    }

    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}