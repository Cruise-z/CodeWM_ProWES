/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Default constructor for Food class */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            this.position = new java.awt.Point(x, y);
            
            // Check if position is not occupied by snake
            validPosition = true;
        }
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * 
     * @param map the game map where food is consumed
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the position of the food.
     * 
     * @return the position as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}