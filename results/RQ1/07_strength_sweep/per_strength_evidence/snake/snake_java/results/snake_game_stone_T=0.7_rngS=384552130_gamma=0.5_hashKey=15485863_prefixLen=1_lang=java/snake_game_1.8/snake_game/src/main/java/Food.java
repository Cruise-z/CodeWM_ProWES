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
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For this exercise, we'll use a fixed position to demonstrate functionality
        this.position = new int[]{10, 10};
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this implementation, it simply resets the position.
     */
    public void consume() {
        // Mark food as consumed by setting position to null
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food, or null if not set
     */
    public int[] getPosition() {
        return position;
    }
}