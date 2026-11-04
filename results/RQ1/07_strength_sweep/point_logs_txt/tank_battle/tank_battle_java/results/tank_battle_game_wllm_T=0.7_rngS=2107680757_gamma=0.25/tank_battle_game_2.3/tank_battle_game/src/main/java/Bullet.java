/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes the bullet at the specified position.
     * 
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * In this simplified implementation, moves right by default.
     */
    public void move() {
        this.x += MOVE_DISTANCE;
    }

    // Getters for bullet properties
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}