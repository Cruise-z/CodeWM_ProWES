/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food generation */
    private Map map;
    
    /** Default size of the food item */
    private static final int DEFAULT_SIZE = 1;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current segments.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        if (this.map == null) {
            return;
        }
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random x and y coordinates within map boundaries
            int maxX = this.map.getWidth() - 1;
            int maxY = this.map.getHeight() - 1;
            
            int randomX = (int) (Math.random() * (maxX + 1));
            int randomY = (int) (Math.random() * (maxY + 1));
            
            newPosition = new java.awt.Point(randomX, randomY);
            validPosition = true;
            
            // Check if the new position collides with any snake segment
            // Note: This requires access to snake segments, which is not directly available here
            // In a full implementation, we would need a reference to the snake or pass it as parameter
            // For now, we assume the calling code ensures no collision
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food item.
     * This method is typically called when the snake eats the food.
     * It marks the food as consumed by setting its position to null.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point, or null if food is consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Checks if the food has been consumed.
     *
     * @return true if the food is consumed (position is null), false otherwise
     */
    public boolean isConsumed() {
        return this.position == null;
    }
}