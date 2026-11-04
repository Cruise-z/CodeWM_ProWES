/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food position */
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
     * The position is randomly selected within the map boundaries.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        int x = random.nextInt(maxX + 1);
        int y = random.nextInt(maxY + 1);
        
        // Set the new food position
        position.setLocation(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future functionality).
     */
    public void consume() {
        // Placeholder for future implementation
    }
}