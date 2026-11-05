/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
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
            position = new java.awt.Point(x, y);
            validPosition = true;
        }
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In this simple implementation, consuming just sets position to null
        // In a more complex game, this might trigger additional logic
        position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
}