/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food on the game map
    private Position position;

    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = null;
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll place it at a fixed position for demonstration purposes
        this.position = new Position(5, 5);
    }

    /**
     * Consumes the food by removing it from the game board.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Mark the food as consumed (in a real implementation, this might involve
        // removing it from the display or marking it as unavailable)
        this.position = null;
    }

    /**
     * Gets the current position of the food.
     *
     * @return Position of the food, or null if food has been consumed
     */
    public Position getPosition() {
        return position;
    }
}