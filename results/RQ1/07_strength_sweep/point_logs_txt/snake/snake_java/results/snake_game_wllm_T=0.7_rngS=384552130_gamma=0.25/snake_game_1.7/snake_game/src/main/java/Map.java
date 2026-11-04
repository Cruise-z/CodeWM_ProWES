/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries, collision detection, and checking if positions are occupied.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** 2D array to represent occupied cells on the map */
    private boolean[][] occupied;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions and creates an empty occupied array.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.occupied = new boolean[width][height];
        clearOccupied();
    }
    
    /**
     * Checks for collision between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // Check bounds
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return true; // Consider out-of-bounds as occupied
        }
        
        return occupied[x][y];
    }
    
    /**
     * Clears the occupied array, marking all positions as unoccupied.
     */
    public void clearOccupied() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                occupied[x][y] = false;
            }
        }
    }
    
    /**
     * Marks a position as occupied.
     *
     * @param x x coordinate to mark as occupied
     * @param y y coordinate to mark as occupied
     */
    public void setOccupied(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            occupied[x][y] = true;
        }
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