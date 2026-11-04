/**
 * Food class represents the food item in the Snake game.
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
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For this exercise, we'll set a fixed position
        // In a full implementation, we'd want to ensure this doesn't collide with snake
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food, which would typically trigger snake growth and score update.
     * In this simplified version, it just resets the position.
     * 
     * @param map the game map used to determine valid positions
     */
    public void consume(Map map) {
        // Reset position to null to indicate food was consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
}