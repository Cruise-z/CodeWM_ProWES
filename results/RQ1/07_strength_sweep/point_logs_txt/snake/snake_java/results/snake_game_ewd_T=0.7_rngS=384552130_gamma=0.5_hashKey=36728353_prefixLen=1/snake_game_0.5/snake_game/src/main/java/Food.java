/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions on the map and provides
 * access to its current position.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructs a new Food instance with a default position.
     * The actual position will be set by calling generate().
     */
    public Food() {
        // Initialize position to null until generated
        this.position = new int[]{-1, -1};
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     *
     * @param map the game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a fixed position
        // In a real implementation, this would find a random valid position
        this.position[0] = 5;
        this.position[1] = 5;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}