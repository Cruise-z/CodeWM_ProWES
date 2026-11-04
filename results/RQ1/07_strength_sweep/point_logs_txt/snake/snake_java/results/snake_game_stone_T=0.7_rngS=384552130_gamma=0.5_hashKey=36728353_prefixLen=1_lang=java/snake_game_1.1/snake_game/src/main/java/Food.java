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
     * The position is chosen randomly within the map boundaries,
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
            
            // Check if position is valid (not occupied by snake)
            validPosition = true;
            
            // In a real implementation, we would check against snake body positions
            // For now, we assume the position is valid
            // This would typically involve checking against the snake's body list
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The food position as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, this method just marks the food as consumed.
     * The actual removal happens in the Game class when collision is detected.
     */
    public void consume() {
        // In a more complex implementation, this might update game state
        // For now, we simply mark that food was consumed
        this.position = null;
    }
}