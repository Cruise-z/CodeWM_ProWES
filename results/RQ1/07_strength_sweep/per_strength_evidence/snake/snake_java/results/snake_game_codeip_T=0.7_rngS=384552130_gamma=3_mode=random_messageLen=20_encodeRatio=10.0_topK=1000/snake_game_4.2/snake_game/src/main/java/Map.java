/**
 * Map class represents the game map where the snake moves and collisions are checked.
 * It defines the boundaries of the game area and provides methods to check for collisions.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries (walls).
     *
     * @param position The position to check
     * @return true if the position collides with the boundaries, false otherwise
     */
    public boolean collidesWithWalls(java.awt.Point position) {
        return !isInBounds(position);
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method should be called with the snake's body positions.
     *
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        // This method will be called with snake's body positions
        // Since we don't have direct access to snake's body here,
        // we assume this check is done externally by the Game class
        // This implementation is a placeholder
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check collision with walls
        java.awt.Point head = snake.getHead();
        if (collidesWithWalls(head)) {
            return true;
        }
        
        // Check collision with self
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}