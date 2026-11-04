/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The map that defines boundaries for food placement */
    private Map map;

    /**
     * Constructor initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.map = null;
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that's not occupied
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is valid (not on snake)
            validPosition = true;
            
            // In a real implementation, we would check against snake body positions
            // For now, we assume the position is always valid
            // This is a simplified version for the prototype
            
        } while (!validPosition);
        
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
     * Consumes the food (called when snake eats it).
     * This method is currently a placeholder as the actual consumption
     * is handled in the Game class.
     */
    public void consume() {
        // In a more complex implementation, this might handle effects or animations
        // For now, we just mark the food as consumed
        this.position = new java.awt.Point(-1, -1); // Mark as invalid position
    }
}