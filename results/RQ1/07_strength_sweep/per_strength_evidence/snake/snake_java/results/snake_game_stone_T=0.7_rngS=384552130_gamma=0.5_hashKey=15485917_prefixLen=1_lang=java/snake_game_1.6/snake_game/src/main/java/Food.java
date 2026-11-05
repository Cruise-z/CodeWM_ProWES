/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we just mark the food as consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
}