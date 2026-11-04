/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor to initialize a tank with given position.
     * 
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * This is a simplified implementation that moves the tank by 10 units in random direction.
     */
    public void move() {
        // Simplified movement logic - move by 10 units in random direction
        int direction = (int) (Math.random() * 4); // 0:up, 1:right, 2:down, 3:left
        switch (direction) {
            case 0: // Up
                y -= 10;
                break;
            case 1: // Right
                x += 10;
                break;
            case 2: // Down
                y += 10;
                break;
            case 3: // Left
                x -= 10;
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if firing is successful, otherwise null
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet at current tank position
        return new Bullet(x, y);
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
}