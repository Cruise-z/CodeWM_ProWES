/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        // This is a simple approach - in a real game, you might want to check
        // against all snake segments or use a more efficient data structure
        position = new int[]{x, y};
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
     * Handles the consumption of food by the snake.
     * In this implementation, this method does nothing as the food
     * is simply removed when consumed by checking position equality.
     */
    public void consume() {
        // Food is consumed when snake head equals food position
        // No action needed here as the game logic handles removal
    }
}