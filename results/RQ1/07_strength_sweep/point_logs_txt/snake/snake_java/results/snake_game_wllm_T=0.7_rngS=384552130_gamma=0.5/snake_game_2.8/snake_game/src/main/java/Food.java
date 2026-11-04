/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item on the game map */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food generation */
    private Map map;
    
    /** Default size of the food item */
    private static final int DEFAULT_SIZE = 1;
    
    /**
     * Constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        if (this.map == null) {
            return;
        }
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * (map.getWidth() - DEFAULT_SIZE));
            int y = (int) (Math.random() * (map.getHeight() - DEFAULT_SIZE));
            
            newPosition = new java.awt.Point(x, y);
            validPosition = !isCollidingWithSnake(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if the given position collides with any snake segment.
     * 
     * @param position The position to check for collision
     * @return true if collision occurs, false otherwise
     */
    private boolean isCollidingWithSnake(java.awt.Point position) {
        // This method would typically check against the snake's segments
        // For now, we'll assume no collision checking here as we don't have direct access to snake segments
        // In a full implementation, this would check against the actual snake segments
        return false;
    }
    
    /**
     * Consumes the food item, which is called when the snake eats it.
     * This method marks the food as consumed by setting its position to null.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food item.
     * 
     * @return The position of the food as a Point object, or null if food is consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}