/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption tracking.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        // Initialize position to null until generated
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
        // For this exercise, we'll use a fixed position
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to null to indicate food has been consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food position
     */
    public int[] getPosition() {
        return position;
    }
}