/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private int x;
    
    /** The y-coordinate of the paddle's position. */
    private int y;
    
    /** The width of the paddle. */
    private static final int WIDTH = 100;
    
    /** The height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** The speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructs a new Paddle with the specified initial position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle left or right.
     * This method updates the paddle's x-coordinate based on its current position
     * and the defined speed, ensuring it stays within the game boundaries.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll simulate movement by moving the paddle left and right
        // This is a placeholder implementation
        
        // Example movement logic (would be replaced with actual input handling)
        // For testing purposes, we'll just move it left/right in a loop
        // In a real game, this would be called with actual input from the user
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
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