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
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * 
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that's not occupied by the snake
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this basic implementation, it just resets the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger score updates
        // or other game events
        generate(new Map()); // Generate new food at a default position
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}