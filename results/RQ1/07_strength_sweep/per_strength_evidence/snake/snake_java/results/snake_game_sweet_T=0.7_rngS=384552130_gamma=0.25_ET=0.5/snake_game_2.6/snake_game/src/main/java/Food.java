/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current position.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Initialize with default position
        position = new java.awt.Point(DEFAULT_POSITION);
        
        // Keep generating new positions until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Create new position
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if this position collides with any snake segment
            validPosition = !map.isOccupiedBySnake(newPosition);
            
            // If valid, set the new position
            if (validPosition) {
                position = newPosition;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future features).
     */
    public void consume() {
        // Placeholder for future functionality
    }
}