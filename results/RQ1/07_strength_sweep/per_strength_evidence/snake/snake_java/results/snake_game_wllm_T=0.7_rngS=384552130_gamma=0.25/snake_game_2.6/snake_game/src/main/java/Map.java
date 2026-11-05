/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods to check collisions and determine if a position is occupied.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The game map represented as a 2D array */
    private boolean[][] grid;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions and creates the grid.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.grid = new boolean[width][height];
        
        // Initialize the grid to all false (empty)
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = false;
            }
        }
    }
    
    /**
     * Checks for collision between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if a given position on the map is occupied.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // Check bounds first
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return true; // Consider out-of-bounds as occupied
        }
        
        return grid[x][y];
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
    
    /**
     * Resets the map to its initial state.
     * Clears all occupied positions.
     */
    public void reset() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = false;
            }
        }
    }
}