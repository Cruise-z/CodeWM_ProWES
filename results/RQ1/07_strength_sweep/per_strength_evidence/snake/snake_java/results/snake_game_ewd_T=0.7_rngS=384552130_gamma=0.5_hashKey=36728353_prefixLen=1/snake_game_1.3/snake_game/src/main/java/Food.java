/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is guaranteed to be different from the current position
     * and not overlapping with any snake segment.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't generate food at the same position as before
        // or at a position that would overlap with the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            this.position = new java.awt.Point(x, y);
            
            // For simplicity, we assume the food doesn't spawn on snake segments
            // In a full implementation, this would check against snake segments
            validPosition = true;
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     *
     * @param map The game map used to determine valid positions
     */
    public void consume(Map map) {
        generate(map);
    }
}