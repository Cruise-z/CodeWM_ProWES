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
     * Checks if a given point collides with the boundaries of the map.
     *
     * @param point the point to check for collision
     * @return true if the point is outside the map boundaries, false otherwise
     */
    public boolean checkCollision(Point point) {
        return point.x < 0 || point.x >= WIDTH || point.y < 0 || point.y >= HEIGHT;
    }
}