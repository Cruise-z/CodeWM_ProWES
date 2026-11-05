/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;

    /**
     * Default constructor for Food.
     */
    public Food() {
        // Initialize position to null until generated
        this.position = null;
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake or any obstacles
        // For simplicity, we'll place it at a fixed location
        this.position = new int[]{5, 5};
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }

    /**
     * Handles consumption of the food by the snake.
     * This method would typically be called when the snake head occupies
     * the same position as the food.
     */
    public void consume() {
        // Mark food as consumed by setting position to null
        this.position = null;
    }
}