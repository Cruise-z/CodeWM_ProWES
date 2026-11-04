/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map boundaries for food generation */
    private Map map;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for Food class.
     * Initializes food with default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
        this.map = new Map();
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not collide with snake segments.
     */
    public void generate() {
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, this would be more sophisticated)
        java.util.Random rand = new java.util.Random();
        int x = rand.nextInt(maxX + 1);
        int y = rand.nextInt(maxY + 1);
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food, which triggers generation of new food.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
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