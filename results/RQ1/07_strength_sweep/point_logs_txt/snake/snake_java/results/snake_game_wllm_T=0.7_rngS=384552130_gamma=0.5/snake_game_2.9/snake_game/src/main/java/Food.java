/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map that defines valid positions for food */
    private Map map;
    
    /** Default position for food generation */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructor initializes the food with default values.
     * 
     * @param map The game map used to determine valid food positions
     */
    public Food(Map map) {
        this.map = map;
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to be within the map boundaries.
     */
    public void generate() {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the position is within valid bounds
        int x = (int) (Math.random() * (maxX + 1));
        int y = (int) (Math.random() * (maxY + 1));
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food by generating a new position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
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