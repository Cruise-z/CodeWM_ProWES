/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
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
            
            // Check if the position is not occupied by the snake
            validPosition = !isOnSnake(position, map.getSnake());
        }
    }
    
    /**
     * Checks if the given position is occupied by any part of the snake.
     * 
     * @param position The position to check
     * @param snake The snake to check against
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isOnSnake(java.awt.Point position, java.util.List<java.awt.Point> snakeBody) {
        for (java.awt.Point segment : snakeBody) {
            if (segment.equals(position)) {
                return true;
            }
        }
        return false;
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
     * In this simple implementation, we just need to mark that food was consumed.
     * The actual generation of new food is handled by the Game class.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we simply acknowledge consumption
    }
}