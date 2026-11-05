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
        // against all snake segments more efficiently
        while (map.isOccupied(x, y)) {
            x = (int) (Math.random() * map.getWidth());
            y = (int) (Math.random() * map.getHeight());
        }
        
        // Set the food position
        this.position = new int[]{x, y};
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
     * This method doesn't need to do anything special currently,
     * but can be extended for future features.
     */
    public void consume() {
        // Food is consumed, position will be regenerated
        // No action needed here for basic functionality
    }
}