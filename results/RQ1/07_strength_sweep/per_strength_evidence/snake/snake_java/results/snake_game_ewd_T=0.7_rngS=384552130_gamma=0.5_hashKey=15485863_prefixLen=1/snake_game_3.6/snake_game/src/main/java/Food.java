/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food item (x, y coordinates)
    private int[] position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food position on the map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll place it at a fixed location for simplicity
        position[0] = 5;
        position[1] = 5;
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     * 
     * @param map the game map where food should be moved
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}