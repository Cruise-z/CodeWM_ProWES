/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = !map.isOccupied(newPosition);
        } while (!validPosition);
        
        // Set the food position
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food (currently a placeholder method).
     * In a more complex implementation, this might trigger events or animations.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include sound effects, visual feedback, etc.
    }
}