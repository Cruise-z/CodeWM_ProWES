/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor for Food.
     */
    public Food() {
        this.position = new int[]{-1, -1}; // Initialize to invalid position
    }
    
    /**
     * Generates a new food position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find an empty spot on the map
        // For simplicity, we'll just place it at a fixed location
        // In a full implementation, this should avoid placing food on snake body
        this.position[0] = 5;
        this.position[1] = 5;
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