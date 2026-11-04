/**
 * Food class represents the food entity in the game.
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
        // Generate a random position until we find one not occupied by the snake
        java.awt.Point newPosition;
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
        } while (map.isOccupied(newPosition)); // Keep generating until position is free
        
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this implementation, we simply mark the food as consumed
     * by setting its position to null. The actual generation happens
     * in the generate method.
     */
    public void consume() {
        this.position = null;
    }
}