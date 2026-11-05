/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It handles boundary checking and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;

    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }

    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        return isInBounds(point.x, point.y);
    }

    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method checks if the snake's head hits the wall or collides with its own body.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if head collides with any body segment
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (segments.get(i).equals(head)) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Checks for collision between two points.
     * This is used to determine if the snake's head has eaten food.
     *
     * @param point1 First point to compare
     * @param point2 Second point to compare
     * @return true if the points are equal, false otherwise
     */
    public boolean isCollision(java.awt.Point point1, java.awt.Point point2) {
        return point1.equals(point2);
    }

    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}