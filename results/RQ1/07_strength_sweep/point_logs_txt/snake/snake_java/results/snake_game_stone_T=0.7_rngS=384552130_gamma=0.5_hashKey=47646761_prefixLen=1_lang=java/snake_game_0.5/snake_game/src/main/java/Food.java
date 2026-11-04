/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Constructor initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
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
            
            // Check if the position is valid (not occupied by snake)
            if (map.isValidPosition(x, y)) {
                this.position = new java.awt.Point(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Consumes the food by moving it off the map.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Move food off the map to indicate it's been consumed
        this.position.setLocation(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}