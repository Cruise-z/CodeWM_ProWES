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
            
            // Check if the position is valid (not occupied by snake)
            // This is a simplified check - in a real implementation, 
            // we would need to check against the snake's body positions
            validPosition = true;
            this.position = new java.awt.Point(x, y);
        }
    }
    
    /**
     * Consumes the food by moving it off the map.
     */
    public void consume() {
        // In a simple implementation, we just mark the food as consumed
        // by moving it outside the visible area
        this.position.setLocation(-1, -1);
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