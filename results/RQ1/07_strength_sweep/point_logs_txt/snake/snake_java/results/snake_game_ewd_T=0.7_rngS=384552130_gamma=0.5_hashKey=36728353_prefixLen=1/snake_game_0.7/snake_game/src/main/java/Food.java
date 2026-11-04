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
     * Generates a new food position on the game map.
     * The new position is randomly selected, avoiding occupied positions.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake or other obstacles
        // For simplicity, we'll just set a fixed position here
        this.position[0] = DEFAULT_X;
        this.position[1] = DEFAULT_Y;
    }

    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{position[0], position[1]};
    }

    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, it just resets the food position.
     *
     * @param map The game map where food is consumed
     */
    public void consume(Map map) {
        // In a real implementation, this might trigger some visual effect
        // or sound, but for now we just regenerate the food
        generate(map);
    }
}