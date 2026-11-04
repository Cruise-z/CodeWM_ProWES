/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right.
     * This method updates the paddle's x-position based on the given direction.
     * It ensures the paddle stays within the game boundaries.
     *
     * @param direction the direction to move (-1 for left, 1 for right)
     */
    public void move(int direction) {
        // Calculate new x position based on direction and speed
        double newX = x + (direction * PADDLE_SPEED);
        
        // Ensure paddle doesn't move outside the game area
        // Assuming game width is 800 (from Game.java)
        final int GAME_WIDTH = 800;
        if (newX >= 0 && newX <= GAME_WIDTH - PADDLE_WIDTH) {
            x = newX;
        }
    }
    
    /**
     * Getter method for the paddle's x-coordinate.
     *
     * @return the x-coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Getter method for the paddle's y-coordinate.
     *
     * @return the y-coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Getter method for the paddle's width.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Getter method for the paddle's height.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}