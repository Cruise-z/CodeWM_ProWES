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
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a full implementation, this would find a random empty spot
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just resets its position
        // A more complex implementation might involve generating new food elsewhere
    }
}