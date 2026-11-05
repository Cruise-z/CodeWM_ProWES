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
        int x = (int) (Math.random() * (maxX + 1));
        int y = (int) (Math.random() * (maxY + 1));
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food by moving it to a new random position.
     * 
     * @param map The game map for generating new food position
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}