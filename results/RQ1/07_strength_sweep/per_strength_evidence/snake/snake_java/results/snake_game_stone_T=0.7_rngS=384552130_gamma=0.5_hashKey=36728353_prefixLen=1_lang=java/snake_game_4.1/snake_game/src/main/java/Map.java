/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and validation of positions.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is valid (within map boundaries), false otherwise
     */
    public boolean isValidPosition(Position position) {
        return position.getX() >= 0 && position.getX() < WIDTH &&
               position.getY() >= 0 && position.getY() < HEIGHT;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check for collision
     * @return true if the position is out of bounds, false otherwise
     */
    public boolean checkCollision(Position position) {
        return !isValidPosition(position);
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}