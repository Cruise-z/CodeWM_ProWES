/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int dx;
    private int dy;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position with movement vector.
     * 
     * @param x The initial x-coordinate of the bullet
     * @param y The initial y-coordinate of the bullet
     * @param dx The change in x position per update
     * @param dy The change in y position per update
     */
    public Bullet(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Moves the bullet according to its velocity vector.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    // Getters for testing purposes
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}