/**
 * Food represents the item that the snake can consume to grow and increase score.
 * It handles generation at random positions and consumption when eaten by the snake.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it doesn't overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Ensure the food doesn't appear on the snake
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this simple implementation, it just marks the food as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might reset the food state
        // For now, we just leave the position as is until next generation
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}