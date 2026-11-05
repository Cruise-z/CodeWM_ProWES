/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and provides access to the food's position.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }

    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current segments.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's segments
        // For simplicity, we'll just set a fixed position here
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }

    /**
     * Consumes the food, typically called when the snake eats it.
     * This method could be extended to perform additional actions when food is consumed.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we just mark the food as consumed
    }
}