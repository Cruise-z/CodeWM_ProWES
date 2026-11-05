/**
 * Food class represents the food item in the Snake game.
 * It handles the generation of food at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item
    private int[] position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        this.position = new int[]{10, 10}; // Placeholder for actual random generation
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
}