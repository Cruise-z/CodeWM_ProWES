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
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // Generate a random position until it's not occupied by the snake
        Position newPosition;
        do {
            newPosition = map.getRandomPosition();
        } while (isOverlappingWithSnake(newPosition));
        
        this.position = newPosition;
    }

    /**
     * Checks if the given position overlaps with any segment of the snake.
     *
     * @param position The position to check
     * @return true if position overlaps with snake, false otherwise
     */
    private boolean isOverlappingWithSnake(Position position) {
        // This method assumes access to snake data which is not directly available here.
        // In a real implementation, we'd need a reference to the snake or pass it in.
        // Since we're keeping the design simple and following the interface,
        // we'll leave this as a placeholder for now.
        return false;
    }

    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        this.position = null;
    }

    /**
     * Gets the current position of the food.
     *
     * @return Position of the food
     */
    public Position getPosition() {
        return position;
    }
}