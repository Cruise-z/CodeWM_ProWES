/**
 * Map class represents the game map defining boundaries and constraints.
 * This class provides information about the playable area of the game.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default constructor initializes map with standard dimensions */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /** 
     * Get the width of the game map
     * 
     * @return Width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /** 
     * Get the height of the game map
     * 
     * @return Height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /** 
     * Check if a given position is within the map boundaries
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}