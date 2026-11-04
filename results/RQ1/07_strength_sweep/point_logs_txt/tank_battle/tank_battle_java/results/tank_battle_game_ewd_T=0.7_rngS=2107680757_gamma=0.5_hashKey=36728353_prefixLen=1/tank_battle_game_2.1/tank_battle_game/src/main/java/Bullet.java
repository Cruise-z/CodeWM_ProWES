/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    /** The x coordinate of the bullet */
    private int x;
    
    /** The y coordinate of the bullet */
    private int y;
    
    /** The width of the bullet */
    private static final int WIDTH = 10;
    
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
     * Moves the bullet forward in its current direction.
     * For simplicity, this implementation moves the bullet to the right.
     */
    public void move() {
        // Move bullet to the right
        this.x += SPEED;
    }

    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate of the bullet
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate of the bullet
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the bullet.
     *
     * @return the width of the bullet
     */
    public static int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bullet.
     *
     * @return the height of the bullet
     */
    public static int getHeight() {
        return HEIGHT;
    }
}