/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructs a new Food instance with default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates food at a random position on the game map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the position is within valid bounds
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a more complex implementation, this might reset or prepare for next food
        // For now, we just mark it as consumed by setting position to null or invalid
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}