/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int WIDTH = 10;
    private static final int HEIGHT = 4;

    /**
     * Constructor for Bullet class.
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
        // For simplicity, we'll just move the bullet right
        // In a real game, this would depend on direction
        this.x += SPEED;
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
}