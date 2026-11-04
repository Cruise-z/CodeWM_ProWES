/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on player input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's top-left corner
     * @param y the y coordinate of the paddle's top-left corner
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the left boundary of the game area.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the right boundary of the game area.
     */
    public void moveRight() {
        // Assuming game width is 800 as defined in Game class
        this.x = Math.min(800 - WIDTH, this.x + SPEED);
    }
    
    /**
     * Updates the paddle's position.
     * In a real implementation, this would be called every frame.
     */
    public void move() {
        // Placeholder for future input handling
        // For now, paddle doesn't move automatically
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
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