/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food item (x, y coordinates)
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random valid position
        // For simplicity, we'll set a fixed position here
        this.position[0] = 10;
        this.position[1] = 10;
    }
    
    /**
     * Consumes the food item when snake eats it.
     * In a real implementation, this might reset or prepare for next generation.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include sound effects, animations, etc.
    }
    
    /**
     * Gets the current position of the food item.
     * 
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}