/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It defines the boundaries of the game and handles collision detection.
 */
public class Map {
    /** The width of the game map in cells */
    private int width;
    
    /** The height of the game map in cells */
    private int height;
    
    /** 2D array representing the game grid, true means occupied */
    private boolean[][] grid;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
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
     * Checks if a given position is occupied by the snake.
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
     * Marks a position as occupied on the map.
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
     * Marks a position as unoccupied on the map.
     *
     * @param x The x-coordinate to unmark
     * @param y The y-coordinate to unmark
     */
    public void free(int x, int y) {
        if (isValidPosition(x, y)) {
            grid[x][y] = false;
        }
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
        
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (!isValidPosition(head.x, head.y)) {
            return true;
        }
        
        // Check if head collides with any body segment
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 0; i < body.size(); i++) {
            java.awt.Point segment = body.get(i);
            if (head.equals(segment)) {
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
    
    /**
     * Gets the body segments of the snake for collision checking.
     * 
     * @return The list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        // This method is intentionally left empty as the body information
        // is accessed directly through the Snake class in checkCollision method
        // This is a placeholder to satisfy the interface requirement
        return new java.util.ArrayList<>();
    }
}