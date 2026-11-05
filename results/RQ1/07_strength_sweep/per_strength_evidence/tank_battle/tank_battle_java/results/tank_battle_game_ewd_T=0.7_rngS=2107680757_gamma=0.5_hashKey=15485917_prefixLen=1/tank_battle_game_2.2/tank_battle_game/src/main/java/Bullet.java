/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int speed;
    private static final int DEFAULT_SPEED = 10;

    /**
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     * @param speed bullet speed
     */
    public Bullet(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    /**
     * Constructor for the Bullet class with default speed.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this(x, y, DEFAULT_SPEED);
    }

    /**
     * Moves the bullet based on its current speed.
     * This is a simplified movement implementation - moves right.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += speed;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSpeed() {
        return speed;
    }
}