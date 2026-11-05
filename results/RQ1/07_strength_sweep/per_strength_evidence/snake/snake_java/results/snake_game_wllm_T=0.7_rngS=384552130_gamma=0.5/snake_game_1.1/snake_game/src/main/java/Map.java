/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods for checking collisions and determining if a position is occupied.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** 2D array to represent the map state */
    private boolean[][] grid;

    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.grid = new boolean[width][height];
        initializeGrid();
    }

    /**
     * Initializes the grid to its default state.
     * All cells are initially unoccupied.
     */
    private void initializeGrid() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = false;
            }
        }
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
     * Checks if a given position is occupied by the snake or other obstacles.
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
     * Marks a position as occupied.
     *
     * @param x The x-coordinate to mark
     * @param y The y-coordinate to mark
     */
    public void occupy(int x, int y) {
        if (isValidPosition(x, y)) {
            grid[x][y] = true;
        }
    }

    /**
     * Clears a position, making it available again.
     *
     * @param x The x-coordinate to clear
     * @param y The y-coordinate to clear
     */
    public void clear(int x, int y) {
        if (isValidPosition(x, y)) {
            grid[x][y] = false;
        }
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
     * Checks for collisions between the snake and various elements on the map.
     * Collision occurs if the snake hits the boundary or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            throw new IllegalArgumentException("Snake cannot be null");
        }
        
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isValidPosition(head.x, head.y)) {
            return true;
        }
        
        // Check if head collides with body (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}