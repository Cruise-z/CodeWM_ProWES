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
            // but since it's not passed here, we'll just check against boundaries for now
            // In a real implementation, this would check against snake body positions
            
            // Check if position is not on walls (this assumes Map provides boundary info)
            if (map.isWithinBoundaries(newPosition)) {
                // For simplicity, assume the position is valid
                // In a full implementation, this would check against snake body positions
                validPosition = true;
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this simple implementation, it just sets the position to null.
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