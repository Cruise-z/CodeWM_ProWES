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
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates food at a random position within the given map boundaries.
     * 
     * @param map The game map defining valid boundaries for food placement
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't place food at invalid positions
        java.awt.Point newPosition;
        do {
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            newPosition = new java.awt.Point(x, y);
        } while (map.isPositionOccupied(newPosition));
        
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
     * @return The Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Sets the position of the food.
     * 
     * @param position The new position to set
     */
    public void setPosition(java.awt.Point position) {
        this.position = position;
    }
}