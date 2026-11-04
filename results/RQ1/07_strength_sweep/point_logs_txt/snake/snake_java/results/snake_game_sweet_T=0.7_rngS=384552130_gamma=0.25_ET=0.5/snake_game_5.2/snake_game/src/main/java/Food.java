/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the game map.
     * The position is chosen such that it does not overlap with the snake.
     * 
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position for the food
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a position not occupied by snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            this.position = new java.awt.Point(x, y);
            
            // Check if the position is not occupied by the snake
            validPosition = !map.isOccupiedBySnake(this.position);
        }
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food (currently a placeholder method).
     * In a more complex implementation, this might trigger events or animations.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include visual effects, sound, etc.
    }
}