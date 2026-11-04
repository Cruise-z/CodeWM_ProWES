/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** Default constructor initializes food at a random position */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll use a fixed position here
        // In a real implementation, this would be randomized
        this.position = new Position(5, 5);
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // Food is consumed, no action needed in this simple implementation
        // In a more complex version, this might trigger regeneration
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}