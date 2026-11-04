/**
 * Map class represents the game map defining boundaries and collision areas.
 * It handles map dimensions and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor for the Map class.
     * Initializes the map with specified width and height.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(Position position) {
        return position.getX() >= 0 && position.getX() < width &&
               position.getY() >= 0 && position.getY() < height;
    }

    /**
     * Checks if a given position collides with the map boundaries or other obstacles.
     * This method checks if the position is outside the map boundaries.
     *
     * @param position The position to check for collision
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(Position position) {
        return !isInBounds(position);
    }

    /**
     * Checks if a given position is occupied by any part of the snake.
     * This method is used to ensure food doesn't spawn on top of the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(Position position) {
        // This method would typically check against snake body positions
        // For now, we assume no obstacles other than boundaries
        // In a full implementation, this would check against the snake's body
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return The width of the game map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return The height of the game map
     */
    public int getHeight() {
        return height;
    }
}