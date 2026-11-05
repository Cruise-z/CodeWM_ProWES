/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The game map used to determine valid food positions */
    private Map map;
    
    /** Default size of the food item */
    private static final int DEFAULT_SIZE = 1;
    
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
     * ensuring it doesn't collide with the snake's current position.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        this.map = map;
        
        // Generate a random position until we find a valid one
        java.awt.Point newPosition;
        boolean isValidPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            newPosition = new java.awt.Point(x, y);
            isValidPosition = !map.isCollision(newPosition);
            
        } while (!isValidPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * It sets the food position to null to indicate consumption.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food item.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Checks if the food has been consumed.
     *
     * @return true if food has been consumed, false otherwise
     */
    public boolean isConsumed() {
        return this.position == null;
    }
}