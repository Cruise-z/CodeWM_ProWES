/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Point position;
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Point(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if the position is not occupied by the snake
            if (!map.isOccupied(x, y)) {
                position = new Point(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future functionality).
     */
    public void consume() {
        // Placeholder for future implementation
    }
}