/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;

    /**
     * Constructor for Bullet.
     * Initializes bullet at given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet forward.
     * This method updates the bullet's position based on its speed.
     */
    public void move() {
        // Move bullet upward (assuming y-axis increases downward)
        this.y -= SPEED;
        
        // In a real implementation, you might want to check boundaries
        // and remove bullets that go off-screen
    }

    /**
     * Get the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
}