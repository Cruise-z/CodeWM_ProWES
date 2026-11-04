/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * This class handles map boundaries, checking if positions are occupied, and collision detection.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /** The game map represented as a 2D array */
    private final boolean[][] grid;
    
    /**
     * Default constructor for the Map class.
     * Initializes the game map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.grid = new boolean[width][height];
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks if a given position on the map is occupied.
     * This method is used to ensure food doesn't spawn on top of the snake.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        if (!isValidPosition(x, y)) {
            return true; // Consider out-of-bounds as occupied
        }
        return grid[x][y];
    }
    
    /**
     * Marks a position on the map as occupied.
     * This is used when placing snake segments or food on the map.
     *
     * @param x The x-coordinate to mark
     * @param y The y-coordinate to mark
     */
    public void setOccupied(int x, int y) {
        if (isValidPosition(x, y)) {
            grid[x][y] = true;
        }
    }
    
    /**
     * Clears a position on the map, making it unoccupied.
     * This is used when removing snake segments or food from the map.
     *
     * @param x The x-coordinate to clear
     * @param y The y-coordinate to clear
     */
    public void clearOccupied(int x, int y) {
        if (isValidPosition(x, y)) {
            grid[x][y] = false;
        }
    }
    
    /**
     * Checks for collisions between the snake and the game boundaries or itself.
     * This method is used in the game update loop to determine if the game should end.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isValidPosition(head.x, head.y)) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}