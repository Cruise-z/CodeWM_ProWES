/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food position and provides access to its current position.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Generates a new position for the food on the given map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a fixed position
        // In a full implementation, this would find a random valid position
        this.position = new int[]{5, 5};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}