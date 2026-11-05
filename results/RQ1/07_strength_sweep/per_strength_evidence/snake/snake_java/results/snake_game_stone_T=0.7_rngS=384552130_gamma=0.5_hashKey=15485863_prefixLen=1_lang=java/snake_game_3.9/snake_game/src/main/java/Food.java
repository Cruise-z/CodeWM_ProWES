/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food item
    private int[] position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        // Initialize position to a default value
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food item at a random position on the map.
     * 
     * @param map the game map where the food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // For now, we'll set it to a fixed position as a placeholder
        this.position[0] = 5;
        this.position[1] = 5;
    }
    
    /**
     * Gets the current position of the food item.
     * 
     * @return an array containing the x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of the food item.
     * In this simple implementation, this method doesn't do anything,
     * but it could be extended to perform actions when food is consumed.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include effects like score increase, speed boost, etc.
    }
}