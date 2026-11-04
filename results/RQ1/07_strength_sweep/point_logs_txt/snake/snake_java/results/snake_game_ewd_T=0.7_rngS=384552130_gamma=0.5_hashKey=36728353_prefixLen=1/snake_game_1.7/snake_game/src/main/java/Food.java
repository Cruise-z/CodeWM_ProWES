/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The default position for food generation */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates food at a random position on the map
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't generate food at the same position as the snake
        java.awt.Point newPosition;
        do {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
        } while (isPositionOccupied(newPosition, map));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake or other obstacles
     * 
     * @param position The position to check
     * @param map The game map
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(java.awt.Point position, Map map) {
        // In a simple implementation, we just check if the position is on the map
        // A more complex implementation might check against snake body positions
        return !map.isValidPosition(position);
    }
    
    /**
     * Consumes the food (typically called when snake eats it)
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food
     * 
     * @return The position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Resets the food to its default state
     */
    public void reset() {
        this.position = DEFAULT_POSITION;
    }
}