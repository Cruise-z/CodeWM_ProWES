/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private final int width;
    
    /** Height of the paddle. */
    private final int height;
    
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private final int y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified dimensions and position.
     *
     * @param width width of the paddle
     * @param height height of the paddle
     * @param x initial x position of the paddle
     * @param y initial y position of the paddle
     */
    public Paddle(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * The paddle cannot move outside the window boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle cannot move outside the window boundaries.
     */
    public void moveRight() {
        // Assuming a window width of 800 as defined in Game.java
        final int WINDOW_WIDTH = 800;
        this.x = Math.min(WINDOW_WIDTH - this.width, this.x + PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle based on input.
     * In a real implementation, this would be called based on user input.
     */
    public void move() {
        // Placeholder for input handling
        // In a real game, this would respond to keyboard input
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return this.height;
    }
}