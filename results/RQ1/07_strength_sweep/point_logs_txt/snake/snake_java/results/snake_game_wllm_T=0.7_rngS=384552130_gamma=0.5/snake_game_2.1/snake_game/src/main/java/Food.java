/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation - in a real implementation, 
        // you might want to ensure the position doesn't collide with the snake
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food item.
     * In this simple implementation, we just reset the position.
     * A more complex implementation might involve removing the food
     * and generating a new one immediately.
     */
    public void consume() {
        // For now, we just reset the position to default
        // In a more advanced implementation, this might trigger generation of new food
        this.position = DEFAULT_POSITION;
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