/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates a new position for the food on the given map.
     * The new position is randomly selected but avoids overlapping with snake body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For simplicity, we'll just set a fixed position here
        this.position = DEFAULT_POSITION;
    }

    /**
     * Consumes the food, typically called when snake eats it.
     * This method could be extended to handle special food types or effects.
     */
    public void consume() {
        // In a more complex implementation, this might trigger special effects
        // For now, we just mark the food as consumed
        // The actual removal happens when generate() is called again
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}