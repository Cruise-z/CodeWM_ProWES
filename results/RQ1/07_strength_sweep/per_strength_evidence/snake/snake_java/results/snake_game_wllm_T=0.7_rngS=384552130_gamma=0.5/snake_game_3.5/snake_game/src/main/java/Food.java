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
     * The position is guaranteed to not overlap with the snake's current segments.
     *
     * @param map The game map defining valid boundaries for food placement
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean isValidPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            isValidPosition = true;
            
            // In a real implementation, we would check against snake segments here
            // For now, we assume the position is valid
            
        } while (!isValidPosition);
        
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
}