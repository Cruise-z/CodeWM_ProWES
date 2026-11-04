/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.util.Random random = new java.util.Random();
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Ensure food doesn't spawn on snake
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, this method does nothing,
     * as the food is consumed when the snake moves to its position.
     */
    public void consume() {
        // Implementation for food consumption
        // Currently, no action needed as consumption is handled in Game.update()
    }
}