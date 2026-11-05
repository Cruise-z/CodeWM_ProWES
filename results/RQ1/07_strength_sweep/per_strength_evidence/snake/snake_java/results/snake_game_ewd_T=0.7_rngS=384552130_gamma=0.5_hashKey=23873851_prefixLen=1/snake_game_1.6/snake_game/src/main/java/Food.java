/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not on snake body)
            validPosition = !map.isSnakeAtPosition(newPosition);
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
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this simple implementation, it just sets position to null.
     */
    public void consume() {
        this.position = null;
    }
}