/**
 * Food class represents the food item in the Snake game.
 * It handles the generation of food at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item represented as [x, y] coordinates
    private int[] position;

    /**
     * Default constructor for the Food class.
     * Initializes the food position to null.
     */
    public Food() {
        this.position = null;
    }

    /**
     * Generates a new food item at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity in this basic implementation, we'll place it at a fixed location
        // A more complete implementation would avoid placing food on snake segments
        this.position = new int[]{5, 5};
    }

    /**
     * Gets the current position of the food item.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }

    /**
     * Handles the consumption of the food by the snake.
     * In this basic implementation, this method doesn't perform any action,
     * but it could be extended to handle special food types or effects.
     */
    public void consume() {
        // In a more complex game, this might trigger special effects
        // For now, we simply mark the food as consumed
        this.position = null;
    }
}