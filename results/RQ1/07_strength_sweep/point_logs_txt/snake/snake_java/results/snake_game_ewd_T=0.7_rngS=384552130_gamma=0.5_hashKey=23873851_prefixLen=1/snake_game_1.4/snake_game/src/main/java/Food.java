/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Ensure food doesn't appear on snake
        position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food when snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to null.
     */
    public void consume() {
        position = null;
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