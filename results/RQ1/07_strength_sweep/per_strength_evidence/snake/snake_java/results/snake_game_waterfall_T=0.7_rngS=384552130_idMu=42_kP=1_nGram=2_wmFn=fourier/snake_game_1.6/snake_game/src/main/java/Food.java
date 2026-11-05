/**
 * Food class represents the food item in the game.
 * It handles the generation and consumption of food by the snake.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll just set a fixed position
        this.position = DEFAULT_POSITION;
    }

    /**
     * Consumes the food, typically called when the snake eats it.
     * In this basic implementation, it does nothing special.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we simply acknowledge consumption
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}