/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle's top-left corner
     * @param y      the y coordinate of the paddle's top-left corner
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left or right.
     * This method updates the paddle's x-coordinate based on its current position
     * and the defined paddle speed, ensuring it stays within the window boundaries.
     */
    public void move() {
        // In a real implementation, this would respond to keyboard input
        // For now, we'll simulate movement by moving the paddle back and forth
        // This is just a placeholder - actual implementation would depend on input handling
        
        // Example of movement logic (to be replaced with proper input handling):
        // if (leftKeyPressed) {
        //     x -= PADDLE_SPEED;
        // } else if (rightKeyPressed) {
        //     x += PADDLE_SPEED;
        // }
        
        // Keep paddle within window boundaries
        // Assuming window width is 800 based on Game class constants
        final int WINDOW_WIDTH = 800;
        if (x < 0) {
            x = 0;
        } else if (x + width > WINDOW_WIDTH) {
            x = WINDOW_WIDTH - width;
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
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}