/**
 * Food class represents the food item in the game.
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
        
        // Ensure food doesn't appear at snake's initial position
        // This is a simple approach - in a real game, we'd want to ensure
        // the food doesn't spawn on top of the snake
        position = new Position(
            (int) (Math.random() * maxX),
            (int) (Math.random() * maxY)
        );
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently just resets position).
     * In a more complex implementation, this might trigger scoring or other events.
     */
    public void consume() {
        // Food is consumed by moving it to a new location
        // This is handled by the game loop when collision is detected
    }
}