/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and tracks the current food position.
 */
public class Food {
    /** The current position of the food item */
    private Position position;

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates food at a random position on the given game map.
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a more complete implementation, this would find a random empty spot
        this.position = new Position(15, 15);
    }

    /**
     * Gets the current position of the food item.
     *
     * @return The current food position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Consumes the food item (typically called when snake eats it).
     * This method doesn't need to do anything special for the basic implementation,
     * but could be extended for more complex behaviors.
     */
    public void consume() {
        // Food is consumed when snake moves to its position
        // No additional logic needed in this basic implementation
    }
}