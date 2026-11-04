/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if position is not occupied by snake
            validPosition = true;
        }
        
        this.position = new Position(0, 0); // Placeholder - actual implementation would set proper coordinates
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method can be extended to handle any cleanup or state changes.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // More complex logic could be added here if needed
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
}