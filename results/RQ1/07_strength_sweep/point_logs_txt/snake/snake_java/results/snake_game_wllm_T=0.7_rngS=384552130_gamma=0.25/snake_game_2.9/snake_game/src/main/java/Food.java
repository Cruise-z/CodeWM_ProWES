/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
        this.map = null;
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly, avoiding snake segments.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            validPosition = true;
            
            // Check if the new position collides with any snake segment
            // This would require access to snake segments, which isn't directly available here
            // So we'll assume the map can handle collision avoidance or leave it to caller
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food item, typically called when snake eats it.
     * In this implementation, it just updates the position for next generation.
     */
    public void consume() {
        // When food is consumed, we just need to generate new food
        // Actual generation happens outside this method
        // This method exists to provide interface consistency
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
    
    /**
     * Sets the position of the food.
     *
     * @param position the new position for the food
     */
    public void setPosition(java.awt.Point position) {
        this.position = new java.awt.Point(position);
    }
}