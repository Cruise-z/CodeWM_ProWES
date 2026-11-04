/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default bullet size
    private static final int BULLET_WIDTH = 10;
    private static final int BULLET_HEIGHT = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes the bullet at the specified position.
     *
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one unit to the right.
     * This is a simplified implementation for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move right by 15 units each time
        this.x += 15;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return BULLET_WIDTH;
    }

    public int getHeight() {
        return BULLET_HEIGHT;
    }
}