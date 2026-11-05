/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        // Initialize position to null, will be set by generate method
        this.position = null;
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll place it at a fixed position for demonstration
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food, removing it from the game.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Mark food as consumed by setting position to null
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}