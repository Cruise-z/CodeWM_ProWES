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
        // For now, we'll just set a fixed position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which typically means removing it from the map
     * and triggering the snake growth and score update
     */
    public void consume() {
        // In a more complex implementation, this might trigger animations
        // or sound effects, but for now we just mark it as consumed
        // by setting its position to a sentinel value or null
        this.position = null;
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