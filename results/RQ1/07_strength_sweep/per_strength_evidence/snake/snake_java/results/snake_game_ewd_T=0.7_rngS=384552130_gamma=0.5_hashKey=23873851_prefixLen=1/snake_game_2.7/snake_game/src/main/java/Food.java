/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructor initializes the food with a default position
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the game map
     * 
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that is not occupied by the snake or other obstacles
        // For now, we'll use a simple fixed position for demonstration
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it
     */
    public void consume() {
        // In a real implementation, this might trigger regeneration
        // or other side effects
        // For now, we'll just mark the food as consumed
        // (In practice, the food would be regenerated elsewhere)
    }
    
    /**
     * Gets the current position of the food
     * 
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}