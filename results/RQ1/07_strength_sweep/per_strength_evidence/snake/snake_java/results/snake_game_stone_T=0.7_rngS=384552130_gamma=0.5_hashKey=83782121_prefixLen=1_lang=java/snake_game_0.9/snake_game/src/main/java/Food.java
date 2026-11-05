/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    // Default food position
    private static final int[] DEFAULT_POSITION = {5, 5};

    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Generates a new food position on the map.
     * In a real implementation, this would avoid placing food on snake segments.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a fixed position
        // In a full implementation, this would find a random valid position
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position.clone();
    }

    /**
     * Handles food consumption when the snake eats it.
     * In this basic implementation, it just resets the position.
     *
     * @param map the game map
     */
    public void consume(Map map) {
        // In a more complex implementation, this might trigger special effects
        // For now, we just regenerate the food
        generate(map);
    }
}