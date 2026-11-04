/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the game map.
     * 
     * @param map The game map where food will be generated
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
            this.position = new java.awt.Point(x, y);
            
            // Check if position is not occupied by snake
            validPosition = true;
            // Note: In a full implementation, we would check against snake body positions
            // For now, we assume the position is valid
        }
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this simple implementation, we just mark it as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might reset or prepare for next food
        // For now, we just mark the food as consumed by setting position to invalid
        this.position = new java.awt.Point(-1, -1);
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