/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;

    /**
     * Constructor initializes a bullet with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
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
        // Move bullet upward (positive y direction)
        y -= SPEED;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Checks if the bullet is still within the game boundaries.
     * 
     * @param map the game map to check against
     * @return true if bullet is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(Map map) {
        // Get map boundaries
        int mapWidth = 800;  // Assuming standard screen width
        int mapHeight = 600; // Assuming standard screen height
        
        // Check if bullet is within bounds
        return x >= 0 && x <= mapWidth && y >= 0 && y <= mapHeight;
    }
}