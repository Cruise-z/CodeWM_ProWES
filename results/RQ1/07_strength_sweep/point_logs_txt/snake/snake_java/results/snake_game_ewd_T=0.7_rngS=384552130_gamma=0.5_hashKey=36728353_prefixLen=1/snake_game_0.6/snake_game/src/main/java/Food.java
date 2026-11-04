/**
 * Food represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates a new food item at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one not occupied by the snake
        java.awt.Point newPosition;
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
        } while (map.isOccupied(newPosition)); // Keep generating until position is free
        
        this.position = newPosition;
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
     * In this implementation, this method doesn't need to do anything special
     * since the food position is simply replaced when a new one is generated.
     */
    public void consume() {
        // Food consumption logic can be extended here if needed
        // For now, we just let the game logic handle the removal of the food position
    }
}