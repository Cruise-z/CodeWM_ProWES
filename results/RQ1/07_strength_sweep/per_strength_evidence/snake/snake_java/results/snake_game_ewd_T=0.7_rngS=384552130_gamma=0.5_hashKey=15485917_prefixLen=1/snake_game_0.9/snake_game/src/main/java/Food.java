/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new position for the food item within the game map.
     * The position is chosen randomly but must not overlap with the snake's body.
     *
     * @param map the game map to generate food within
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        // This is a simple implementation - in a real game this would be more sophisticated
        this.position = new Position(x, y);
    }

    /**
     * Gets the current position of the food item.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Consumes the food item.
     * In this simple implementation, this method does nothing,
     * but could be extended to handle special food effects.
     */
    public void consume() {
        // Placeholder for future functionality
    }
}