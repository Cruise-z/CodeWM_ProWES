/**
 * Map class represents the game map that defines boundaries and constraints.
 * This class provides information about the playable area of the game.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 800;
    
    /** Height of the game map */
    private static final int HEIGHT = 600;
    
    /** X coordinate of the map's top-left corner */
    private static final int MAP_X = 0;
    
    /** Y coordinate of the map's top-left corner */
    private static final int MAP_Y = 0;
    
    /** 
     * Get the boundaries of the map as a rectangle
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X, MAP_Y, WIDTH, HEIGHT);
    }
    
    /** 
     * Check if a point is within the map boundaries
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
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
     * Check if a tank is within the map boundaries
     * 
     * @param tank tank to check
     * @return true if tank is within map boundaries, false otherwise
     */
    public boolean isTankWithinBoundaries(Tank tank) {
        return isWithinBoundaries(tank.getX(), tank.getY());
    }
}