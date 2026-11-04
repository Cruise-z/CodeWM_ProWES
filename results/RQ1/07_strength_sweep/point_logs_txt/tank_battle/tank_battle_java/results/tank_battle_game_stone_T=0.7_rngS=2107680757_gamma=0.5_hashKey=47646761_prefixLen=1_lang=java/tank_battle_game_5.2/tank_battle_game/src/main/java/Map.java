/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the map */
    private int width;
    
    /** The height of the map */
    private int height;
    
    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return An integer array containing [width, height]
     */
    public int[] getBoundaries() {
        return new int[]{this.width, this.height};
    }
}