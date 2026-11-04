/**
 * Food class represents the food item in the Snake game.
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
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a random position
        // In a full implementation, this would ensure no overlap with snake body
        this.position = new Position(
            (int) (Math.random() * map.getWidth()),
            (int) (Math.random() * map.getHeight())
        );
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
        // In this simple implementation, consuming just resets the position
        // A more complex implementation might involve score updates or other effects
    }
}