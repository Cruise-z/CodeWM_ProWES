/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    /** The x coordinate of the bullet's position */
    private int x;
    
    /** The y coordinate of the bullet's position */
    private int y;
    
    /** The speed at which the bullet moves */
    private static final int SPEED = 10;
    
    /** The size of the bullet */
    private static final int SIZE = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with given coordinates.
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
     * This is a simplified implementation that moves the bullet in a straight line.
     */
    public void move() {
        // Simplified movement logic - moving upward
        this.y -= SPEED;
    }

    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the size of the bullet.
     *
     * @return the size of the bullet
     */
    public int getSize() {
        return SIZE;
    }
}