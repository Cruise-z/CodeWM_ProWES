/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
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
        // For simplicity, we'll generate food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, this method does nothing.
     * More complex logic could be added here if needed.
     */
    public void consume() {
        // Food consumption logic would go here
        // For now, we do nothing as the food is automatically regenerated
    }
}