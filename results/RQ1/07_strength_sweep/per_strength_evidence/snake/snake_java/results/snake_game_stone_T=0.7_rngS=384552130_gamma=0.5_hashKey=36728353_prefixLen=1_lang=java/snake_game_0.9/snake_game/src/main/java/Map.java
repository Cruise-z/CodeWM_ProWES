/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It defines the boundaries of the game and handles collision detection.
 */
public class Map {
    /** The width of the game map in cells */
    private int width;
    
    /** The height of the game map in cells */
    private int height;
    
    /** The default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** The default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;
    
    /** 2D array to represent occupied cells on the map */
    private boolean[][] occupied;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions and creates an empty occupancy grid.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.occupied = new boolean[width][height];
        initializeOccupancyGrid();
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.occupied = new boolean[width][height];
        initializeOccupancyGrid();
    }
    
    /**
     * Initializes the occupancy grid to all false values.
     * This indicates no cells are initially occupied.
     */
    private void initializeOccupancyGrid() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                occupied[x][y] = false;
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
        return occupied[x][y];
    }
    
    /**
     * Marks a cell as occupied.
     *
     * @param x The x-coordinate of the cell to mark
     * @param y The y-coordinate of the cell to mark
     */
    public void setOccupied(int x, int y) {
        if (isValidPosition(x, y)) {
            occupied[x][y] = true;
        }
    }
    
    /**
     * Marks a cell as unoccupied.
     *
     * @param x The x-coordinate of the cell to unmark
     * @param y The y-coordinate of the cell to unmark
     */
    public void setUnoccupied(int x, int y) {
        if (isValidPosition(x, y)) {
            occupied[x][y] = false;
        }
    }
    
    /**
     * Checks if a given position corresponds to the snake's initial position.
     * This is used to avoid placing food at the snake's starting location.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is the snake's initial position, false otherwise
     */
    public boolean isInitialSnakePosition(int x, int y) {
        // Assuming snake starts at center of the map
        int centerX = width / 2;
        int centerY = height / 2;
        return x == centerX && y == centerY;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        if (head == null) {
            return true;
        }
        
        int headX = head.x;
        int headY = head.y;
        
        // Check if head is out of bounds
        if (!isValidPosition(headX, headY)) {
            return true;
        }
        
        // Check if head collides with body (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            java.awt.Point segment = body.get(i);
            if (segment.x == headX && segment.y == headY) {
                return true;
            }
        }
        
        return false;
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