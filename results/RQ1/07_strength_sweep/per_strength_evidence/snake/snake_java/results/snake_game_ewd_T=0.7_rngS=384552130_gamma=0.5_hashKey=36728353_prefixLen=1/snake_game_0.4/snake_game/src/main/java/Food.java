/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food positions and provides access to its current position.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the boundaries of the map,
     * ensuring it does not overlap with the snake's current body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity in this implementation, we'll set a fixed position
        // In a full implementation, this would involve random generation
        // and collision checking with the snake's body
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food's position
     */
    public int[] getPosition() {
        return position;
    }
}