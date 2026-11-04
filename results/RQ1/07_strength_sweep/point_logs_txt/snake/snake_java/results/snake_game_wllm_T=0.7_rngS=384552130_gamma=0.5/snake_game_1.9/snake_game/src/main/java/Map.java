/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods for checking collisions and determining if a position is occupied.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /** 2D array to represent the map state */
    private final boolean[][] grid;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.grid = new boolean[width][height];
        initializeGrid();
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new boolean[width][height];
        initializeGrid();
    }
    
    /**
     * Initializes the grid to default state (all cells unoccupied).
     */
    private void initializeGrid() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = false;
            }
        }
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     *
     * @param snake The snake to check collision for
     * @return true if collision with boundary occurred, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        Snake.Position head = snake.getHeadPosition();
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @param snake The snake to check collision for
     * @return true if self-collision occurred, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if the snake has collided with any obstacle or boundary.
     *
     * @param snake The snake to check collision for
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // Check bounds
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
}