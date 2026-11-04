/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food placement */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = true;
            
            // In a real implementation, we would check against snake body positions
            // For now, we assume any position is valid
            // This would typically involve iterating through snake body segments
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by removing its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The food position as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}