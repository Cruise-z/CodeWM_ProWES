/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption logic.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;

    /**
     * Generates a new food position on the game map.
     * The position is randomly placed within the map boundaries,
     * ensuring it doesn't overlap with the snake's current segments.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with snake segments
        // For now, we'll use a fixed position for simplicity
        this.position = new java.awt.Point(15, 15);
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     * In a full implementation, this might trigger sound effects or animations.
     */
    public void consume() {
        // In a real implementation, this might reset the food or trigger events
        // For now, we'll just mark the food as consumed
        this.position = null;
    }
}