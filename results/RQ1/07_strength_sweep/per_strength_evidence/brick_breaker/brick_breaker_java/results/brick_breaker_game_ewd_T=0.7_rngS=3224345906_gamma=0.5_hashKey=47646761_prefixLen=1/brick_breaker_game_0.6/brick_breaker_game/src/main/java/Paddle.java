/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int SPEED = 5;

    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle based on its current position and speed.
     * In a full implementation, this would respond to user input.
     * For this simplified version, it moves the paddle horizontally.
     */
    public void move() {
        // Simple horizontal movement - in a real game this would respond to input
        x += SPEED;
        
        // Keep paddle within window bounds
        if (x < 0) {
            x = 0;
        }
        
        // Assuming a window width of 800 (same as in Game.java)
        if (x > 800 - WIDTH) {
            x = 800 - WIDTH;
        }
    }

    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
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