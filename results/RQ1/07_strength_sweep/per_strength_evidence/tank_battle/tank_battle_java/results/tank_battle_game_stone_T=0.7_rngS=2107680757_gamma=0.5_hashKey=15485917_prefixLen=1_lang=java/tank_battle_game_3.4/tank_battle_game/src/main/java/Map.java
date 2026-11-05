/**
 * Map class represents the game map defining boundaries and constraints.
 * This class provides information about the playable area of the game.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 800;
    
    /** Height of the game map */
    private static final int HEIGHT = 600;
    
    /** Default constructor initializes the map with standard dimensions */
    public Map() {
        // Map is initialized with default width and height
    }
    
    /** 
     * Get the boundaries of the map as a rectangle
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
}