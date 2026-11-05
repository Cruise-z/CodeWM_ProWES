/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if this position is already occupied by snake
            validPosition = !map.isOccupiedBySnake(newPosition);
        } while (!validPosition);
        
        // Set the new food position
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Handles food consumption when snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * and let the caller handle generating new food.
     */
    public void consume() {
        // In a more complex game, this might trigger animations or sound effects
        // For now, we simply mark the food as consumed by setting position to null
        this.position = null;
    }
}