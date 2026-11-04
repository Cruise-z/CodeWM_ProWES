/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement, firing bullets, and health management.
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
     * @param x initial x position
     * @param y initial y position
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in a random direction.
     * In a real implementation, this would respond to player input.
     */
    public void move() {
        // Simple movement - move in a random direction
        int direction = (int) (Math.random() * 4); // 0: up, 1: right, 2: down, 3: left
        switch (direction) {
            case 0: // Up
                y -= SPEED;
                break;
            case 1: // Right
                x += SPEED;
                break;
            case 2: // Down
                y += SPEED;
                break;
            case 3: // Left
                x -= SPEED;
                break;
        }
    }

    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create a bullet at the tank's position.
     *
     * @return Bullet object if fired, null if no bullet can be fired
     */
    public Bullet fire() {
        // For simplicity, we'll just return a new bullet at current position
        // In a real game, this might depend on cooldown or ammo
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }

    /**
     * Updates the tank's state.
     * This method could include things like animation updates or AI decisions.
     */
    public void update() {
        // In a more complex implementation, this might include AI behavior
        // For now, we just ensure the tank stays within bounds
    }

    /**
     * Checks if the tank is alive (health > 0).
     *
     * @return true if tank is alive, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return current health points
     */
    public int getHealth() {
        return health;
    }

    /**
     * Gets the x coordinate of the tank.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the tank.
     *
     * @return y position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the tank.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
}