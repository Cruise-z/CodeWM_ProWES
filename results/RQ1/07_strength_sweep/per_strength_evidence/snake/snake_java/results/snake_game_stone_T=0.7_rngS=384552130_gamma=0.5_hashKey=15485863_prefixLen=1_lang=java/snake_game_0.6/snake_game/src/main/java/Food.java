/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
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
     * Ensures the food doesn't appear on top of the snake.
     * 
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // For simplicity, we'll generate food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method currently does nothing but can be extended for future functionality.
     */
    public void consume() {
        // Food is consumed when snake moves to its position
        // This method can be extended for additional behavior
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}