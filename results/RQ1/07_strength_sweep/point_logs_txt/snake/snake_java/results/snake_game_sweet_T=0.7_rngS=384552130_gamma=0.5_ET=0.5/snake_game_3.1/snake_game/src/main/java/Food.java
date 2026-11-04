/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food position calculation */
    private final java.util.Random random;
    
    /**
     * Constructs a new Food instance with default configuration.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not overlap with the snake's current segments.
     * 
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        boolean validPosition = false;
        java.awt.Point newPosition;
        
        // Keep generating new positions until we find one that doesn't collide with snake
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position collides with any snake segment
            validPosition = !map.isCollisionWithSnake(newPosition);
        }
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This effectively removes the food from the game.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}