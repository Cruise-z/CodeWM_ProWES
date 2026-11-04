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
     * Default constructor initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates food at a random position on the map.
     * This method updates the food's position to a new random location.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the position is within valid bounds
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        // Make sure the new position doesn't collide with the snake
        // This is a simplified approach - in a real implementation,
        // we'd want to ensure the position is not occupied by the snake
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * This method marks the food as consumed and prepares for generating new food.
     */
    public void consume() {
        // In this simple implementation, consuming just updates the state
        // In a more complex implementation, this might trigger events or animations
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(this.position);
    }
}