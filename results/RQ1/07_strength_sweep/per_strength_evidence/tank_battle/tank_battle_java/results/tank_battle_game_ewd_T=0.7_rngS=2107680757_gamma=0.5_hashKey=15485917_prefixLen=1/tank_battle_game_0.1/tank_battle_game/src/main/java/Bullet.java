/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int damage;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet with given position and damage.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param damage damage amount the bullet will cause
     */
    public Bullet(int x, int y, int damage) {
        this.x = x;
        this.y = y;
        this.damage = damage;
    }

    /**
     * Moves the bullet forward.
     * In a simplified implementation, moves right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getDamage() {
        return damage;
    }
}