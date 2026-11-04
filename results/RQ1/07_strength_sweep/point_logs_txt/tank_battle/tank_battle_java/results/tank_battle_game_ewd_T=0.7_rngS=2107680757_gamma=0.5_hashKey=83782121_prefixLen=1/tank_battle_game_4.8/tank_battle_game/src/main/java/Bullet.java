/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int dx; // Change in x per update
    private int dy; // Change in y per update
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position with movement direction.
     *
     * @param x The initial x coordinate of the bullet
     * @param y The initial y coordinate of the bullet
     * @param dx The change in x per update
     * @param dy The change in y per update
     */
    public Bullet(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Moves the bullet according to its velocity.
     */
    public void move() {
        x += dx * SPEED;
        y += dy * SPEED;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}