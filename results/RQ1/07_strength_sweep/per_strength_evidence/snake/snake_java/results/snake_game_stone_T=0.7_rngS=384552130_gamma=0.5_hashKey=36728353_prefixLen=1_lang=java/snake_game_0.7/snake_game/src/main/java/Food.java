/**
 * Food represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    // Default food position
    private static final int DEFAULT_X = 5;
    private static final int DEFAULT_Y = 5;

    /**
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new int[]{DEFAULT_X, DEFAULT_Y};
    }

    /**
     * Generates a new food position on the map.
     * This method updates the food's position to a random location.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // For now, we'll just set it to a fixed position
        this.position[0] = DEFAULT_X;
        this.position[1] = DEFAULT_Y;
    }

    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map used to determine valid positions
     */
    public void consume(Map map) {
        // Move food to a new position
        generate(map);
    }

    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{position[0], position[1]};
    }
}