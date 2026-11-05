/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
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
     * Constructor for the Tank class.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank based on its current direction.
     * This is a simplified implementation that moves the tank forward.
     */
    public void move() {
        // In a more complex implementation, this would handle turning and movement
        // For now, we simply move the tank forward (e.g., in the positive y direction)
        this.y += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * This method creates and returns a new bullet at the tank's current position.
     *
     * @return Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // In a more advanced implementation, this would consider cooldown periods
        // and weapon type. For simplicity, we create a bullet directly above the tank.
        return new Bullet(x + WIDTH / 2, y, 0, -10);  // Bullet moves upward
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
     * Reduces the tank's health when it gets hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Checks if the tank is still alive.
     *
     * @return true if health is greater than 0, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }
}