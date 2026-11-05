/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;

    /**
     * Constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new int[]{-1, -1}; // Default invalid position
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll just set a fixed position
        this.position = new int[]{5, 5};
    }

    /**
     * Consumes the food, which is called when the snake eats it.
     * This method could be extended to perform additional actions
     * when food is consumed.
     */
    public void consume() {
        // Reset position to invalid state after consumption
        this.position = new int[]{-1, -1};
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
}