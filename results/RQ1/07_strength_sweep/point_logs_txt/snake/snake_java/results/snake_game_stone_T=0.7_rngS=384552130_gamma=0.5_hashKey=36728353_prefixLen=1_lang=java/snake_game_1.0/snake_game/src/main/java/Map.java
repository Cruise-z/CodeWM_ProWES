/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It defines the boundaries of the game and handles collision detection.
 */
public class Map {
    /** The width of the game map in cells */
    private int width;
    
    /** The height of the game map in cells */
    private int height;
    
    /** 2D array representing the game grid, true means occupied, false means empty */
    private boolean[][] grid;
    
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
        this.grid = new boolean[width][height];
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new boolean[width][height];
    }
    
    /**
     * Checks if a given position collides with the map boundaries or with the snake.
     *
     * @param snake The snake to check for collisions
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // Check if coordinates are within bounds
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return true; // Treat out-of-bounds as occupied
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
     * Gets the internal grid representation.
     * 
     * @return The 2D boolean array representing the grid
     */
    public boolean[][] getGrid() {
        return grid;
    }
}