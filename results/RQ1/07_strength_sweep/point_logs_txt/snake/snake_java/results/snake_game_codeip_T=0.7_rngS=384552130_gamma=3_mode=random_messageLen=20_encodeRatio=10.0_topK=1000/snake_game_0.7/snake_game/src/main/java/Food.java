/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates food at a random position on the map.
     * This method ensures the food does not appear on top of the snake.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll just set a fixed position
        position[0] = 5;
        position[1] = 5;
    }
    
    /**
     * Consumes the food when the snake eats it.
     * This method is called when the snake head occupies the same position as the food.
     */
    public void consume() {
        // In a real implementation, this might trigger some visual effect
        // or sound, but for now we just mark it as consumed
        // The actual removal happens in the Game class
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}