/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement logic.
 */
public class Bullet {
    /** The x coordinate of the bullet */
    private int x;
    
    /** The y coordinate of the bullet */
    private int y;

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
     * Moves the bullet by a fixed amount in both x and y directions.
     * In a real implementation, this would contain more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move 15 pixels in the y direction (upward)
        this.y -= 15;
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
}