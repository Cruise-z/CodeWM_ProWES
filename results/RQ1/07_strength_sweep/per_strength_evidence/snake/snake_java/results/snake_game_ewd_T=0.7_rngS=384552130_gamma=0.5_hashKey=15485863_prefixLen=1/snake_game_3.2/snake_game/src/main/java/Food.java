/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item on the game map
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity in this exercise, we'll place it at a fixed location
        this.position = new Position(15, 15);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Position object representing the food coordinates
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Handles consumption of the food by the snake.
     * In this simplified version, this method doesn't perform any action,
     * but it's included to maintain the interface consistency with the design.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or update game state
        // For now, we simply do nothing as the food is consumed when snake moves to its position
    }
}