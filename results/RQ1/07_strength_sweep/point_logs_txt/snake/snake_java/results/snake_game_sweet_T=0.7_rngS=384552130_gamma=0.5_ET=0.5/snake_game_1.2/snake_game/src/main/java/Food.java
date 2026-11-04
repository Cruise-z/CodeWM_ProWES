/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates a new food position on the game map.
     * 
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        int x = random.nextInt(maxX + 1);
        int y = random.nextInt(maxY + 1);
        
        position.setLocation(x, y);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but could be extended for future features).
     */
    public void consume() {
        // Placeholder for future functionality
    }
}