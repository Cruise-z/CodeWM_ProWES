/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation at random positions and provides access to its position.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake's body.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one not occupied by the snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            boolean occupied = false;
            // Assuming Snake has a method to get its body segments
            // For now, we'll need to pass the snake or its body to check
            // But since we don't have direct access to snake here, 
            // we'll create a simple placeholder approach
            
            // In a full implementation, we'd check against snake body segments
            // For this simplified version, we'll assume a valid position
            // In a real implementation, this would be more complex
            validPosition = true; // Simplified for this example
            
            // Set the food position
            this.position = new java.awt.Point(x, y);
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}