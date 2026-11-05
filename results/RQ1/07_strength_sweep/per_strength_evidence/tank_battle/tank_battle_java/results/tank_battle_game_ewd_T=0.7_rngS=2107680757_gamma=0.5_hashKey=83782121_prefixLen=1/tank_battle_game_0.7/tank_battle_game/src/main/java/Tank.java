/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing functionality.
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
     * Constructor for Tank class.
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
     * This is a simplified movement implementation.
     */
    public void move() {
        // For simplicity, we'll just move the tank right
        // In a real game, this would depend on input and direction
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * The bullet is created at the tank's current position.
     *
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        // Assuming the bullet fires to the right
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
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
     * Reduces tank health when hit.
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
     * @return true if tank has health greater than 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }
}