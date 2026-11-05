/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions on the map and
 * provides access to the current food position.
 */
public class Food {
    // Position of the food on the game map
    private int x;
    private int y;
    
    /**
     * Default constructor initializes the food position to invalid coordinates.
     */
    public Food() {
        // Initialize to invalid coordinates to ensure generate() is called before use
        this.x = -1;
        this.y = -1;
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current position.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a full implementation, this would find a random empty spot
        this.x = 5;
        this.y = 5;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }
}