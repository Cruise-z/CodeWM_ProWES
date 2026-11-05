/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    /** The x coordinate of the bullet's position */
    private int x;
    
    /** The y coordinate of the bullet's position */
    private int y;
    
    /** The width of the bullet */
    private static final int WIDTH = 5;
    
    /** The height of the bullet */
    private static final int HEIGHT = 5;
    
    /** The speed at which the bullet moves */
    private static final int SPEED = 10;

    /**
     * Constructor for the Bullet class.
     *
     * @param x the initial x coordinate of the bullet
     * @param y the initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upward.
     * This method updates the bullet's position based on its speed.
     */
    public void move() {
        // Move the bullet upward (negative y direction)
        y -= SPEED;
    }

    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the bullet.
     *
     * @return the width
     */
    public static int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bullet.
     *
     * @return the height
     */
    public static int getHeight() {
        return HEIGHT;
    }
}