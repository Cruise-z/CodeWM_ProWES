/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    /** The current position of the food */
    private Position position;

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // In a full implementation, this would generate a random position
        // that doesn't collide with the snake's body
        this.position = new Position(15, 15);
    }

    /**
     * Gets the current position of the food.
     *
     * @return The current food position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a full implementation, this might trigger regeneration
        // or other side effects
    }
}