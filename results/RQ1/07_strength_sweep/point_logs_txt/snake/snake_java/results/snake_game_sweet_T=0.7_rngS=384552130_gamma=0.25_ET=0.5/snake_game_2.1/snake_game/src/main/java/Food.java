/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /**
     * Generates a new food position on the map.
     * The position is randomly placed within the map boundaries,
     * ensuring it doesn't overlap with the snake's current segments.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            this.position = new java.awt.Point(x, y);
            
            // Check if the position is not occupied by the snake
            validPosition = !map.isOccupied(this.position);
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}