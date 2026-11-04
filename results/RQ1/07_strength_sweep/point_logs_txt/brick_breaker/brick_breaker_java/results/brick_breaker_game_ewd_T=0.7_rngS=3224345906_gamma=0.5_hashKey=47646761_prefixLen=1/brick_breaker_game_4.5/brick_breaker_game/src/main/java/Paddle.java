/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game window.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves */
    private static final int SPEED = 5;
    
    /** Game window width */
    private static final int WINDOW_WIDTH = 800;

    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial X coordinate of the paddle
     * @param y the initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle horizontally.
     * This method should be called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll keep the paddle stationary
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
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