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
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll use a fixed position here
        // In a real implementation, this would be randomized
        this.position = new java.awt.Point(
            (int) (Math.random() * map.getWidth()),
            (int) (Math.random() * map.getHeight())
        );
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // In a more complex game, this might trigger scoring or other effects
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}