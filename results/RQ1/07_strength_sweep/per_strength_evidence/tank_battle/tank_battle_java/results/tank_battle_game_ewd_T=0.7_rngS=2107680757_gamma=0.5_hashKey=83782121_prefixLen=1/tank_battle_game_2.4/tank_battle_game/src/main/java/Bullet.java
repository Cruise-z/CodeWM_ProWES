/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet with given position.
     *
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet based on its current direction.
     * In this simplified implementation, it moves right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
}