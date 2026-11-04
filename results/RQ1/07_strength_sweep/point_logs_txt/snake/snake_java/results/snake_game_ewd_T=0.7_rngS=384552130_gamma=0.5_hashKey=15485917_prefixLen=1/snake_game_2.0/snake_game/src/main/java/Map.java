/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map in cells */
    private int width;
    
    /** The height of the game map in cells */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position collides with the map boundaries or obstacles.
     * This method determines if the snake has hit the wall or itself.
     *
     * @param position the position to check for collision
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        // Check if position is outside the map boundaries
        if (position.x < 0 || position.x >= width || position.y < 0 || position.y >= height) {
            return true;
        }
        
        // In a more complex implementation, this would also check for collisions with obstacles
        // For now, we only check boundary collisions
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}