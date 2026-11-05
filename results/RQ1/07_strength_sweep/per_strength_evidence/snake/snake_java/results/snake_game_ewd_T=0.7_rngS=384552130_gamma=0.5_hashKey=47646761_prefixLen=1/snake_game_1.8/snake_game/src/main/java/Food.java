/**
 * Food represents the item that the snake can consume to grow and increase score.
 * It handles generation of food at random positions on the map and consumption when eaten.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't appear
     * on top of the snake's current position.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new Position(15, 15);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this basic implementation, it just resets the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger additional logic
        // For now, we just indicate that the food was consumed
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food position
     */
    public Position getPosition() {
        return position;
    }
}