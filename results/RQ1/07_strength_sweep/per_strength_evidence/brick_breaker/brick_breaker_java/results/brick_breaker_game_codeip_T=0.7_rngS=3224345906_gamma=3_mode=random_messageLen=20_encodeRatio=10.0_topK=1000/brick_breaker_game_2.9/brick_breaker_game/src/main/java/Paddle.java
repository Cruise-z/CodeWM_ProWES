/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private int x;
    
    /** The y-coordinate of the paddle */
    private int y;
    
    /** The width of the paddle */
    private int width;
    
    /** The height of the paddle */
    private int height;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default dimensions and position.
     */
    public Paddle() {
        this.x = 0;
        this.y = 0;
        this.width = 100;
        this.height = 20;
    }

    /**
     * Moves the paddle to a new position.
     * @param x the new x-coordinate of the paddle
     * @param y the new y-coordinate of the paddle
     */
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle.
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}