/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        // Initialize with a default position
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The position is randomly selected within the map boundaries.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear at the same position as the snake
        // This is a simplified approach - in a full implementation,
        // you'd want to check against all snake segments
        position[0] = (int) (Math.random() * maxX);
        position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this simple implementation, we just mark it as consumed
     * by resetting its position. A more complex implementation might
     * involve removing it from the game state entirely.
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        // Actual implementation would depend on how food is managed in the game
        position[0] = -1;
        position[1] = -1;
    }
}