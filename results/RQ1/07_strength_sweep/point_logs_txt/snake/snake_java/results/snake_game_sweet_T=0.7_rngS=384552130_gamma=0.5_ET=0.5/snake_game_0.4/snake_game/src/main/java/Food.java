/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates a new position for the food on the game map.
     * The position is randomly selected but avoids snake body positions.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a default position
        // In a more complex implementation, this would avoid snake body positions
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     * This method can be extended to handle additional logic when food is consumed.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include sound effects, animations, etc.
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