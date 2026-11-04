/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    // Default position for food
    private static final int DEFAULT_X = 5;
    private static final int DEFAULT_Y = 5;

    /**
     * Constructor for Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new int[]{DEFAULT_X, DEFAULT_Y};
    }

    /**
     * Generates new food position on the game map.
     * This method updates the food's position to a new random location.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // For simplicity, we'll just set it to a fixed position
        this.position[0] = DEFAULT_X;
        this.position[1] = DEFAULT_Y;
    }

    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, this might do additional cleanup
        // For now, we just reset the position
        this.position[0] = DEFAULT_X;
        this.position[1] = DEFAULT_Y;
    }

    /**
     * Gets the current position of the food.
     *
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{position[0], position[1]};
    }
}