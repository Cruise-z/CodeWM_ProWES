/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food.
 */
public class Food {
    /** The current position of the food */
    private Point position;

    /**
     * Generates a new food position on the game map.
     * The new position is randomly selected but not on top of the snake.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a fixed position
        // In a real implementation, this would be randomized
        this.position = new Point(5, 5);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point
     */
    public Point getPosition() {
        return position;
    }

    /**
     * Consumes the food (currently a placeholder method).
     * In a more complex implementation, this might handle scoring or other effects.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include scoring, sound effects, etc.
    }
}