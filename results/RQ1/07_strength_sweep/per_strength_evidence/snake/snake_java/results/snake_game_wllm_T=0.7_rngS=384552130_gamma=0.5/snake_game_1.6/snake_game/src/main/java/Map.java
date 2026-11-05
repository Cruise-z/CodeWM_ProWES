/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Width of the game map
    private int width;
    
    // Height of the game map
    private int height;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with specified dimensions.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries or the snake's body.
     *
     * @param headPosition The position of the snake's head
     * @param snakeBody    The list of positions representing the snake body
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Position headPosition, java.util.List<Position> snakeBody) {
        // Check if head position is outside the map boundaries
        if (headPosition.x < 0 || headPosition.x >= width || 
            headPosition.y < 0 || headPosition.y >= height) {
            return true;
        }
        
        // Check if head position collides with any part of the snake body
        // Skip the first element (head) as it would always match itself
        for (int i = 1; i < snakeBody.size(); i++) {
            Position segment = snakeBody.get(i);
            if (headPosition.x == segment.x && headPosition.y == segment.y) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}