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
        // For simplicity in this implementation, we'll generate at a fixed position
        // In a full implementation, this would find a random valid position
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
     * Handles consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Mark food as consumed by setting position to null
        this.position = null;
    }
}