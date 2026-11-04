/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return the width and height of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}