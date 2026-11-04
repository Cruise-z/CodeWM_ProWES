/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }

    /**
     * Generates a new position for the food on the map.
     * The new position is randomly selected within the map boundaries
     * and must not overlap with the snake's body.
     *
     * @param map the game map that defines boundaries
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll just set a fixed position as an example
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }

    /**
     * Consumes the food, which would typically trigger growth of the snake.
     * In this simple implementation, it just resets the position.
     *
     * @param map the game map that defines boundaries
     */
    public void consume(Map map) {
        generate(map);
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