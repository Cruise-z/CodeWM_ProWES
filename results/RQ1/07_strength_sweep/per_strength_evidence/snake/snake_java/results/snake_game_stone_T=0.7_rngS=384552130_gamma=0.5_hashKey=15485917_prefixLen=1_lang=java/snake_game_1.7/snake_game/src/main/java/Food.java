/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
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
     * Generates a new position for the food on the game map.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, you might want to avoid 
        // placing food on snake body)
        java.util.Random rand = new java.util.Random();
        int x = rand.nextInt(maxX + 1);
        int y = rand.nextInt(maxY + 1);
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food item.
     * In this simple implementation, we just mark the food as consumed
     * by resetting its position. In a more complex game, this might trigger
     * additional behaviors.
     */
    public void consume() {
        // Reset position to default when consumed
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}