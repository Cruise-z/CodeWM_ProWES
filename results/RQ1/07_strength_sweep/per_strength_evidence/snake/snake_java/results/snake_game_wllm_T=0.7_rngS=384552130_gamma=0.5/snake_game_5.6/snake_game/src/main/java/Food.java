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
     * @param map the game map defining valid boundaries
     */
    public void generate(Map map) {
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation - in a real implementation, 
        // you might want to ensure the position doesn't collide with the snake
        int newX = (int) (Math.random() * maxX);
        int newY = (int) (Math.random() * maxY);
        
        this.position = new Position(newX, newY);
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     * 
     * @param map the game map for generating new food position
     */
    public void consume(Map map) {
        generate(map);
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