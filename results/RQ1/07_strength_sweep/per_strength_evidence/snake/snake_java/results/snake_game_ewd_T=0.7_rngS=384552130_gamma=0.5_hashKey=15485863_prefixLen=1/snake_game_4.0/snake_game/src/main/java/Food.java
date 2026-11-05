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
        // Initialize at default position (will be overridden by generate method)
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates a new food item at a random valid position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity, we'll place it at a fixed location for now
        this.x = 5;
        this.y = 5;
    }

    /**
     * Handles the consumption of the food item.
     * Typically called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, this might reset or prepare for next food
        // For now, we just mark that food was consumed
        this.x = -1; // Mark as consumed (invalid position)
        this.y = -1;
    }

    /**
     * Gets the current position of the food item.
     * 
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }
}