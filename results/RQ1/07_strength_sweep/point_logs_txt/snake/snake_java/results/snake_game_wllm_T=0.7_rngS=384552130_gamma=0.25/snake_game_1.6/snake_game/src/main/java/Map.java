/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It handles map boundaries, occupation checks, and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** 2D array to represent occupied positions on the map */
    private boolean[][] occupied;
    
    /** Default constructor for the Map class */
    public Map() {
        // Initialize default map size
        this.width = 20;
        this.height = 20;
        
        // Initialize the occupied array
        this.occupied = new boolean[width][height];
        
        // Initialize all positions as unoccupied
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                occupied[i][j] = false;
            }
        }
    }
    
    /**
     * Checks for collision between the snake and food or walls.
     * 
     * @param snake the snake entity to check collision for
     * @param food the food entity to check collision for
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake, Food food) {
        // Check collision with food (if food exists)
        if (food.getPosition().x >= 0 && food.getPosition().y >= 0) {
            Position head = snake.getHead();
            Position foodPos = food.getPosition();
            
            // Return true if snake head is at the same position as food
            return (head.x == foodPos.x && head.y == foodPos.y);
        }
        
        // No collision with food, return false
        return false;
    }
    
    /**
     * Checks for collision between the snake and walls or itself.
     * 
     * @param snake the snake entity to check collision for
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getHead();
        
        // Check collision with walls
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check collision with self
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // Check bounds first
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return true; // Out of bounds means occupied
        }
        
        return occupied[x][y];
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