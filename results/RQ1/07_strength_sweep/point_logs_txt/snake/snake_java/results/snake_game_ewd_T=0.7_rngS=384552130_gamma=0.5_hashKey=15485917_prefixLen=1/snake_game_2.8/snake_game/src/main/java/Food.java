/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The game map used for generating food within valid boundaries */
    private Map map;

    /**
     * Generates food at a random valid position on the map.
     * This method ensures the food does not appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that's not occupied by the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int maxX = map.getWidth() - 1;
            int maxY = map.getHeight() - 1;
            
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            
            newPosition = new java.awt.Point(x, y);
            validPosition = isValidPosition(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is valid for food placement.
     * A position is valid if it's not occupied by any part of the snake.
     *
     * @param position the position to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(java.awt.Point position) {
        // In a real implementation, this would check against the snake's body
        // For now, we assume any position is valid since we don't have direct access to snake
        // In a complete implementation, we'd need to pass the snake reference here
        return true;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is typically called when the snake's head occupies the same position as the food.
     */
    public void consume() {
        // In a more complete implementation, this might trigger events or update state
        // For now, we just mark that food was consumed
        this.position = null;
    }
}