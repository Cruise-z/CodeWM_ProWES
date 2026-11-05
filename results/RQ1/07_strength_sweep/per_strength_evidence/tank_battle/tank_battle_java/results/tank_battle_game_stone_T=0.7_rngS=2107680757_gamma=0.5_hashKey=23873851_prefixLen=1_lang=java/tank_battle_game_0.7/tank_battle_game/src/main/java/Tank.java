/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;

    /**
     * Constructor for Tank.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank based on its current direction.
     * In a real implementation, this would consider direction.
     * For now, moves randomly within boundaries.
     */
    public void move() {
        // Simple movement logic - move randomly within boundaries
        // In a full implementation, this would consider direction and input
        x += (int)(Math.random() * SPEED * 2) - SPEED;
        y += (int)(Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // For simplicity, fire bullet at current position
        // In a real implementation, this would consider direction
        return new Bullet(x + WIDTH/2, y + HEIGHT/2);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    public int getWidth() {
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Reduces tank's health when hit.
     * 
     * @param damage amount of damage taken
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Checks if tank is destroyed (health <= 0).
     * 
     * @return true if tank is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return health <= 0;
    }
}