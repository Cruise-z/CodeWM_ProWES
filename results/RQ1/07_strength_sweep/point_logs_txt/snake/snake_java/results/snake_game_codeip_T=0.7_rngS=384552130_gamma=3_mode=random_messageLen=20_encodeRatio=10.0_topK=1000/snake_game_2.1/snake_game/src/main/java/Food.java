/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
        } while (map.isOccupied(newPosition)); // Keep generating until we find an empty spot
        
        this.position = newPosition;
    }
    
    /**
     * Gets the position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * This method doesn't need to do anything special since the food is regenerated elsewhere.
     */
    public void consume() {
        // Food consumption logic could be added here if needed
        // For now, we just mark it as consumed by removing its position
        this.position = null;
    }
}