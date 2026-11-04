/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by snake
            if (!map.isOccupied(x, y)) {
                position = new java.awt.Point(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method would typically be called when the snake head occupies the same position as the food.
     * In this implementation, we just mark the food as consumed (by setting position to null).
     * The actual generation of new food should be handled by the generate method.
     */
    public void consume() {
        // Mark food as consumed by setting position to null
        // Note: This approach assumes that generate() will be called after consumption
        position = null;
    }
}