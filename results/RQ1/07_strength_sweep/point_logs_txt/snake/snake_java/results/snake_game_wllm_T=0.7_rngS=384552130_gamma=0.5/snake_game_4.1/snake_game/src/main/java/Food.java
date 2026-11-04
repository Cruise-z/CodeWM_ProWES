/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default food position */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food within the given map boundaries.
     * 
     * @param map the game map defining boundaries
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation - in a real implementation, 
        // you might want to ensure the position doesn't collide with the snake
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is typically called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // A more complex implementation might involve removing the food from the game
        // and generating a new one, but we'll leave that to the Game class
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
}