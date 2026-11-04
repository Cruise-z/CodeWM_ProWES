/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private boolean isPlayerBullet;
    private static final int SPEED = 5;

    /**
     * Constructor to create a new bullet at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param isPlayerBullet true if bullet is fired by player, false if fired by enemy
     */
    public Bullet(int x, int y, boolean isPlayerBullet) {
        this.x = x;
        this.y = y;
        this.isPlayerBullet = isPlayerBullet;
    }

    /**
     * Moves the bullet according to its direction.
     * Player bullets move upward, enemy bullets move downward.
     */
    public void move() {
        if (isPlayerBullet) {
            // Player bullets move upward
            this.y -= SPEED;
        } else {
            // Enemy bullets move downward
            this.y += SPEED;
        }
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Checks if the bullet is fired by the player.
     *
     * @return true if player bullet, false otherwise
     */
    public boolean isPlayerBullet() {
        return this.isPlayerBullet;
    }
}