/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll use a fixed position here
        // In a real implementation, this would be randomized
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // In a more complex game, this might trigger score updates or other effects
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