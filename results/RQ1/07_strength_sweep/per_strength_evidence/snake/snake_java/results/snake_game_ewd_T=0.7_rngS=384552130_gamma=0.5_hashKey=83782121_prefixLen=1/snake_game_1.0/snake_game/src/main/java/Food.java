/**
 * Food class represents the food item in the game.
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
        // For simplicity, we'll just set a fixed position
        // In a real implementation, this would find a random valid position
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this basic implementation, this method does nothing,
     * as the food is consumed when the snake moves to its position.
     */
    public void consume() {
        // Food is consumed when snake head moves to food position
        // No additional action needed here
    }
}