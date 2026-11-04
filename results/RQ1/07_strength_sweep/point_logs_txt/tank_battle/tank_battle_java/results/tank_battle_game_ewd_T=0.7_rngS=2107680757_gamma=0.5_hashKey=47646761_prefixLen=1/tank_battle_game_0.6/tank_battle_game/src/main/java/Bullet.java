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
     * Constructor for the Bullet class.
     * 
     * @param x initial x position
     * @param y initial y position
     * @param damage damage dealt by this bullet
     */
    public Bullet(int x, int y, int damage) {
        this.x = x;
        this.y = y;
        this.damage = damage;
    }

    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - move right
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