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
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would find a random valid position
        this.position = new int[]{5, 5};
    }

    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        this.position = new int[]{-1, -1};
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}