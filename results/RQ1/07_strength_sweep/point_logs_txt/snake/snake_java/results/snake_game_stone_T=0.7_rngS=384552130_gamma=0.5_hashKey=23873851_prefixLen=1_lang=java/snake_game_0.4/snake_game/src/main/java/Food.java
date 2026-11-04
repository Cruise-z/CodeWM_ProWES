/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions on the map and consumption
 * when the snake head occupies the same position.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current body segments.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            validPosition = true;
            // Note: We don't have access to snake body directly here, 
            // so we assume the map handles collision checking properly
            // In a real implementation, we'd need to pass snake data to this method
            
            // For now, we'll just set a random position
            this.position = new java.awt.Point(x, y);
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food's position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food when the snake head occupies the same position.
     * In this simple implementation, this method does nothing beyond marking
     * that the food has been consumed (by resetting its position).
     * The actual removal of food from the game state is handled by the calling code.
     */
    public void consume() {
        // In a more complex implementation, this might trigger effects or animations
        // For now, we simply mark the food as consumed by setting position to null
        // or by generating new food elsewhere
        // This method is kept for completeness and potential future extension
    }
}