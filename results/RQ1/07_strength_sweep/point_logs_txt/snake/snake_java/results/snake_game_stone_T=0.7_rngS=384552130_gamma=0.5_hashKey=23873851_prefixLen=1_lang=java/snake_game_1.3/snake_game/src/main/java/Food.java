/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.random = new java.util.Random();
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the map.
     * The new position is guaranteed to not overlap with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake or walls
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if the position is valid (not on snake or walls)
            if (map.isValidPosition(x, y)) {
                validPosition = true;
                position = new Position(x, y);
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method doesn't need to do anything special since the food
     * is regenerated when needed.
     */
    public void consume() {
        // Food consumption logic can be added here if needed
        // For now, we just let the game regenerate the food
    }
}