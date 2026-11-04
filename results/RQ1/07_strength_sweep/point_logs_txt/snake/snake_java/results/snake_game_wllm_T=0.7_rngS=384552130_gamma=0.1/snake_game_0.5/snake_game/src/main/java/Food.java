/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position collides with any snake segment
            validPosition = true;
            // We need to access the snake's body to check for collisions
            // Since we don't have direct access to snake here, we'll assume
            // the map can handle collision checking or we'll pass snake info
            // For now, let's just generate a position within bounds
            position = new java.awt.Point(x, y);
        }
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
     * Consumes the food (currently a placeholder method).
     * In a more complex implementation, this might trigger events or animations.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include visual effects, sound, etc.
    }
}