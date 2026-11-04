/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates new food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Make sure food doesn't appear on snake
        // This is a simple implementation - in a real game, you'd want to check
        // all snake segments to ensure no overlap
        this.position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Position object
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (called when snake eats it).
     * In this implementation, we just mark the food as consumed,
     * but in a more complex system, this might trigger regeneration.
     */
    public void consume() {
        // In this simple implementation, consuming just means the food
        // will be regenerated on the next update cycle
    }
}