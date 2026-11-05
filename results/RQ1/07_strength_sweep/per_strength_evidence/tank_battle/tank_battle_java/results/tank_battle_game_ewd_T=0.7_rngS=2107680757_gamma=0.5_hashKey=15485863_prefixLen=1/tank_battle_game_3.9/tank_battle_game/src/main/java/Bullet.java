/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement within the game world.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 4;
    
    /**
     * Constructor to create a new bullet at the specified position.
     * 
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by a fixed amount.
     * For simplicity, this implementation moves the bullet right.
     */
    public void move() {
        // Simple movement: move right by 10 pixels
        this.x += 10;
    }
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}