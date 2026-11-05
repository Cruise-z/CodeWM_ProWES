/**
 * Paddle class represents the paddle controlled by the player.
 * It handles the movement of the paddle within the game boundaries.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /** Game width boundary. */
    private static final int GAME_WIDTH = 800;
    
    /**
     * Constructor to initialize the paddle at the specified position.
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
     * This method ensures the paddle stays within the game boundaries.
     */
    public void move() {
        // In a full implementation, this would respond to user input
        // For this simplified version, we'll just keep it stationary
        // In a real game, this would be called with input from the user
        
        // Example of how it might be implemented with user input:
        // if (leftKeyPressed) {
        //     x -= PADDLE_SPEED;
        // }
        // if (rightKeyPressed) {
        //     x += PADDLE_SPEED;
        // }
        //
        // // Keep paddle within game boundaries
        // if (x < 0) {
        //     x = 0;
        // } else if (x + PADDLE_WIDTH > GAME_WIDTH) {
        //     x = GAME_WIDTH - PADDLE_WIDTH;
        // }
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
     * @return paddle width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return paddle height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}