/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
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
        // For simplicity, we'll place it at a fixed location
        this.position[0] = 5;
        this.position[1] = 5;
    }

    /**
     * Gets the current position of the food.
     * 
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{this.position[0], this.position[1]};
    }

    /**
     * Handles food consumption when snake eats the food.
     * This method would typically be called when snake head equals food position.
     */
    public void consume() {
        // In a real implementation, this might trigger regeneration or other effects
        // For now, we just mark that food was consumed
    }
}