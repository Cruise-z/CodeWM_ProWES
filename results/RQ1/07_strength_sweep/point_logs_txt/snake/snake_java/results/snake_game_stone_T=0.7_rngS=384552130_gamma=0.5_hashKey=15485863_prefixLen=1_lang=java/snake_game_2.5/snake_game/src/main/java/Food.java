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
        this.position = new int[2];
    }
    
    /**
     * Generates a new food position on the map.
     * In a real implementation, this would avoid placing food on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate random coordinates within map bounds
        // For simplicity, we'll use a fixed range
        int maxX = 20;
        int maxY = 20;
        
        // Simple random generation (in a real game, this should be more sophisticated)
        this.position[0] = (int) (Math.random() * maxX);
        this.position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Consumes the food, which would typically trigger growth in the snake.
     * In this implementation, it's mainly a placeholder for future expansion.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events
        // or update game state related to food consumption
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position;
    }
}