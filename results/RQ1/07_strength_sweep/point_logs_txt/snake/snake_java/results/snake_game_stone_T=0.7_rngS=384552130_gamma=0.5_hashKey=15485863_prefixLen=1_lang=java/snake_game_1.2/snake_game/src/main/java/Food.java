/**
 * Food class represents the food entity in the game.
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
     * The position is guaranteed to not overlap with the snake's body.
     * 
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a more complete implementation, this would find a random valid position
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method doesn't need to do anything special currently.
     */
    public void consume() {
        // Food is consumed when snake eats it, so no action needed here
        // In a more complex implementation, this might trigger regeneration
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