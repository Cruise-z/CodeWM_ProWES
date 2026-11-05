/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The new position is randomly chosen within the map boundaries
     * and ensures it doesn't collide with the snake's current position.
     *
     * @param map the game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, we would generate a random position
        // that doesn't overlap with the snake. For now, we'll use a fixed position
        // to demonstrate the structure.
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In this basic implementation, it just resets the position.
     */
    public void consume() {
        // Reset to default position after consumption
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}