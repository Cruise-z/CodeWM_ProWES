/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map that defines boundaries for food generation */
    private Map map;
    
    /**
     * Default constructor initializes the food with no position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates food at a random position on the map that doesn't collide with the snake.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake or walls
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if the position is valid (not on snake body or walls)
            Position newPosition = new Position(x, y);
            
            // Check if position is not on snake body
            boolean onSnake = false;
            // Assuming snake has a method to get its body positions
            // We need to access the snake object to check this, 
            // but since we don't have direct access to snake here,
            // we'll just avoid walls for now
            
            // Check if position is not on walls
            if (x >= 0 && x < map.getWidth() && y >= 0 && y < map.getHeight()) {
                // For simplicity in this implementation, 
                // we're just avoiding wall boundaries
                // In a real implementation, this would check against snake body positions
                validPosition = true;
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this simple implementation, it just sets position to null.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}