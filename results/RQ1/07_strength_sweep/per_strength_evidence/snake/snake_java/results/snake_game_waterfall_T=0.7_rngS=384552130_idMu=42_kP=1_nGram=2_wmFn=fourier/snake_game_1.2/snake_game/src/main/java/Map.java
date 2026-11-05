/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game world.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if a given position collides with the map boundaries or with the snake's body.
     * 
     * @param position the position to check for collision
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(Snake.Position position) {
        // Check boundary collision
        if (position.getX() < 0 || position.getX() >= WIDTH || 
            position.getY() < 0 || position.getY() >= HEIGHT) {
            return true;
        }
        
        // In a full implementation, this would also check for collisions with snake body
        // For now, we only check boundaries
        return false;
    }
}