/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default position for food */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the map.
     * The new position is randomly selected but avoids snake positions.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake or other obstacles
        // For now, we'll just set a fixed position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position when consumed
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
}