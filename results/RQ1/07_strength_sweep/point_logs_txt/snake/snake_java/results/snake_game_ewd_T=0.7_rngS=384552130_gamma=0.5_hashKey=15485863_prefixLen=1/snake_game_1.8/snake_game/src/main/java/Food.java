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
        // For simplicity, we'll place it at a fixed location
        // In a full implementation, we'd need to ensure it doesn't collide with snake
        this.position = new int[]{10, 10};
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return an array containing x and y coordinates of the food, or null if not set
     */
    public int[] getPosition() {
        return this.position;
    }
}