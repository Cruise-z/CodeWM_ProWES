/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // For now, we'll use a simple default position
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just sets position to null
        // In a more complex implementation, this might trigger regeneration or other behavior
        this.position = null;
    }
}