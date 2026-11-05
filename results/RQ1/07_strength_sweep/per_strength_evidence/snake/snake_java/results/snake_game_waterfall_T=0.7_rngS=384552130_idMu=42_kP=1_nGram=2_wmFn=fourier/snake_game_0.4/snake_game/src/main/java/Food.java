/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position is not occupied by snake body
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition); // Keep generating until we find a valid position
        
        // Set the food position
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, it just marks the food as consumed
     * (the actual removal happens in the Game class when snake eats it).
     */
    public void consume() {
        // In a more complex implementation, this could trigger events or animations
        // For now, we just mark that food has been consumed
        this.position = null;
    }
}