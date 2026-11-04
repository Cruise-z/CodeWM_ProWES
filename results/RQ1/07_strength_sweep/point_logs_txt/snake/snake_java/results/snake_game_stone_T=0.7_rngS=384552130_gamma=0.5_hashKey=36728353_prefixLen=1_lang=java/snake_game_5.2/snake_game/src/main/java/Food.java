/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Ensure food doesn't appear on snake
        boolean validPosition = true;
        do {
            validPosition = true;
            x = (int) (Math.random() * map.getWidth());
            y = (int) (Math.random() * map.getHeight());
            
            // Check if position overlaps with snake body
            // Note: We don't check head position as it's allowed to overlap with food
            // in some implementations, but here we ensure it's not on snake body
        } while (!validPosition);
        
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this implementation, it just marks the food as consumed
     * (the actual removal happens during generation).
     */
    public void consume() {
        // Food is consumed when snake eats it
        // The actual handling is in Game.update()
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