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
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position overlaps with snake body
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition); // Keep generating until we find a valid position
        
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this implementation, we just mark the food as consumed
     * by setting its position to null.
     */
    public void consume() {
        this.position = null;
    }
}