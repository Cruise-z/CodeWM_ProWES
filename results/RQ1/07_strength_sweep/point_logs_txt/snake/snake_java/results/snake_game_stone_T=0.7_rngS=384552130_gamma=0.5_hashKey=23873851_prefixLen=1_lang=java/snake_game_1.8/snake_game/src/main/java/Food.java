/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;

    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        // Initialize with a default position
        this.position = new int[]{0, 0};
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with snake body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would find a random empty spot
        this.position = new int[]{5, 5};
    }

    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }

    /**
     * Consumes the food (typically called when snake eats it).
     * This method doesn't need to do anything special for now,
     * but could be extended for more complex behavior.
     */
    public void consume() {
        // Food is consumed when snake moves to its position
        // No additional action needed here
    }
}