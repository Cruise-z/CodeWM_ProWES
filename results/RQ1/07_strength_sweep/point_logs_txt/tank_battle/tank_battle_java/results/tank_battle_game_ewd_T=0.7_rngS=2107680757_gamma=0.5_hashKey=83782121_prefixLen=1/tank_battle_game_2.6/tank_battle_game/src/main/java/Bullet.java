/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would move in a specific direction.
     */
    public void move() {
        // For simplicity, move upward (towards smaller y values)
        this.y -= SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
}