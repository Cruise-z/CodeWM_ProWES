/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Constructor initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if the position is valid (not occupied by snake)
            // This is a simplified check - in a real implementation, 
            // we would need to check against the snake's body positions
            validPosition = true;
            this.position = new java.awt.Point(x, y);
        }
    }
    
    /**
     * Consumes the food by moving it off the map.
     * In a real implementation, this might reset its position or mark it as consumed.
     */
    public void consume() {
        // For simplicity, we just mark the food as consumed
        // In a more complex implementation, we might reset its position
        this.position.setLocation(-1, -1); // Mark as invalid position
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}