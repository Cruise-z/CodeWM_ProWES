/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int RADIUS = 5;

    /**
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // In a real implementation, this would handle movement logic
        // For now, we'll just simulate upward movement
        this.y -= SPEED;
    }

    /**
     * Gets the current x position of the bullet.
     *
     * @return x position
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y position of the bullet.
     *
     * @return y position
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the radius of the bullet.
     *
     * @return bullet radius
     */
    public int getRadius() {
        return RADIUS;
    }
}