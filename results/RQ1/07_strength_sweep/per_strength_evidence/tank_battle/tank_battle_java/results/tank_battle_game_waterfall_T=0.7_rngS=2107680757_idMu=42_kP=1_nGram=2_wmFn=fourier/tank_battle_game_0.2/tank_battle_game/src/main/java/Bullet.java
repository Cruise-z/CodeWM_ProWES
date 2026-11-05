/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default values
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor to initialize a bullet at a given position.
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
     * This implementation moves the bullet right by default.
     */
    public void move() {
        // Move right by default
        this.x += MOVE_DISTANCE;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}