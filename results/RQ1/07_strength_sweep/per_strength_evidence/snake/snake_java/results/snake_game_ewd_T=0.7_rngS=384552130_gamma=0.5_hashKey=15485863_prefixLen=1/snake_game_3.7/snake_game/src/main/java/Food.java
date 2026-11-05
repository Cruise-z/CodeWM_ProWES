/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Food position on the game map
    private int x;
    private int y;

    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        // Initialize with default position
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates a new food position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would place food at a random valid position
        // For simplicity, we'll set it to a fixed position for demonstration
        this.x = 5;
        this.y = 5;
    }

    /**
     * Consumes the food item when snake eats it.
     */
    public void consume() {
        // Reset position after consumption
        this.x = -1;
        this.y = -1;
    }

    /**
     * Gets the current position of the food.
     * 
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }
}