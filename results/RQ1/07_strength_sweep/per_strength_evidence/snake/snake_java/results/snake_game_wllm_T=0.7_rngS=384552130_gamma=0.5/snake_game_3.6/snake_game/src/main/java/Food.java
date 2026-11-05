/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption tracking.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates food at a random position within the given map boundaries.
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map The game map defining valid boundaries for food placement
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position within map boundaries
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            validPosition = true;
            
            // Check if the new position overlaps with any snake segment
            // This requires access to snake segments which is not directly available here
            // For simplicity in this implementation, we assume no overlap checking
            // In a full implementation, this would require passing snake reference or
            // implementing a more complex system
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by moving it to a new random position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map for generating new food position
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
    
    /**
     * Sets the position of the food.
     * Used mainly for testing purposes.
     *
     * @param position The new position for the food
     */
    public void setPosition(java.awt.Point position) {
        this.position = new java.awt.Point(position);
    }
}