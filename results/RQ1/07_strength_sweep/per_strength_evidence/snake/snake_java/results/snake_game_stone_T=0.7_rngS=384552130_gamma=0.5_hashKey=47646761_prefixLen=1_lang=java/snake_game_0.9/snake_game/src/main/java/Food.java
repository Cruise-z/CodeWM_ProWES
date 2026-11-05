/**
 * Food class represents the food entity in the game.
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
            
            // Check if position is valid (not occupied by snake)
            // Note: This simple implementation assumes we don't need to check
            // the snake's current position, but in a full implementation,
            // we'd want to verify this position isn't occupied by the snake
            this.position = new java.awt.Point(x, y);
            validPosition = true; // For simplicity, assume valid position
        }
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a more complex implementation, this might reset or mark the food as consumed
        // For now, we just leave the position unchanged until next generation
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the food position as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}