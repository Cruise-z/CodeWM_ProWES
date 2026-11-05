/**
 * Map class represents the game map defining boundaries and constraints.
 * This class provides information about the playable area of the game.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 800;
    
    /** Height of the game map */
    private static final int HEIGHT = 600;
    
    /** Default constructor initializes the map with default boundaries */
    public Map() {
        // Map is initialized with default dimensions
    }
    
    /** 
     * Get the boundaries of the map as a rectangle
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
    
    /** 
     * Check if a point is within the map boundaries
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= 0 && x <= WIDTH && y >= 0 && y <= HEIGHT;
    }
    
    /** 
     * Check if a bullet is within the map boundaries
     * 
     * @param bullet bullet to check
     * @return true if bullet is within map boundaries, false otherwise
     */
    public boolean isBulletWithinBoundaries(Bullet bullet) {
        return isWithinBoundaries(bullet.getX(), bullet.getY());
    }
    
    /** 
     * Get the width of the map
     * 
     * @return map width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /** 
     * Get the height of the map
     * 
     * @return map height
     */
    public int getHeight() {
        return HEIGHT;
    }
}