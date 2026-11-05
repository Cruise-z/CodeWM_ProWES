/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and positioning within the game area.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int MOVE_SPEED = 8;
    
    /** Game area width - used for boundary checking. */
    private static final int GAME_WIDTH = 800;
    
    /** Constructor to initialize the paddle at the specified position. */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Moves the paddle to the left. */
    public void moveLeft() {
        if (x > 0) {
            x -= MOVE_SPEED;
        }
    }
    
    /** Moves the paddle to the right. */
    public void moveRight() {
        if (x < GAME_WIDTH - WIDTH) {
            x += MOVE_SPEED;
        }
    }
    
    /** Updates the paddle's position. In a full implementation, 
     * this would be called in the game loop. */
    public void move() {
        // For now, we don't have input handling, so we just return
        // In a full implementation, this would check for input keys
    }
    
    /** Gets the current X coordinate of the paddle. */
    public double getX() {
        return x;
    }
    
    /** Gets the current Y coordinate of the paddle. */
    public double getY() {
        return y;
    }
    
    /** Gets the width of the paddle. */
    public int getWidth() {
        return WIDTH;
    }
    
    /** Gets the height of the paddle. */
    public int getHeight() {
        return HEIGHT;
    }
}