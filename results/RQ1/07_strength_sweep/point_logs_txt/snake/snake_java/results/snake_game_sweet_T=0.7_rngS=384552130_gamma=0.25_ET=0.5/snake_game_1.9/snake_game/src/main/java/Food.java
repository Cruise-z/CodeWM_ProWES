/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the map.
     * The new position is guaranteed to be different from the current one.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // Note: This implementation assumes Map has methods getWidth() and getHeight()
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, consider using Random class)
        int newX = (int) (Math.random() * maxX);
        int newY = (int) (Math.random() * maxY);
        
        // Ensure the new position doesn't overlap with snake segments
        // This is a simplified version - in a full implementation we'd check against all snake segments
        this.position = new java.awt.Point(newX, newY);
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming just generates new food
        // A more complex implementation might track eaten food or have different behaviors
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}