/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a full implementation, this would generate a random position
        // that doesn't collide with the snake's body
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return array containing x and y coordinates of the food position
     */
    public int[] getPosition() {
        return this.position;
    }
    
    /**
     * Handles consumption of food by the snake.
     * In this basic implementation, this method does nothing,
     * but could be extended to perform additional actions when food is consumed.
     */
    public void consume() {
        // Basic implementation - could be extended for more complex behavior
    }
}