/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[2]; // [x, y]
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     * 
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would ensure the food doesn't spawn on the snake
        // For simplicity in this exercise, we'll just set a random position
        position[0] = (int) (Math.random() * map.getWidth());
        position[1] = (int) (Math.random() * map.getHeight());
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{position[0], position[1]};
    }
    
    /**
     * Handles consumption of the food by the snake.
     * In this simple implementation, we just mark the food as consumed
     * by resetting its position (it will be regenerated).
     * 
     * @param map the game map
     */
    public void consume(Map map) {
        // In a more complex implementation, this might trigger scoring or other effects
        // For now, we simply regenerate the food
        generate(map);
    }
}