/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new position for the food on the map.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, this would use a proper random generator)
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, we just reset the position
        // A more complex implementation might involve generating new food or other logic
        this.position = new Position(-1, -1); // Mark as consumed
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