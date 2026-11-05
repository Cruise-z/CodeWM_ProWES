/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is guaranteed to not overlap with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position that doesn't collide with the snake
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            this.position = new java.awt.Point(x, y);
            
            // Check if the generated position is not occupied by the snake
            validPosition = !map.isOccupiedBySnake(this.position);
        }
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map used to determine valid positions
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}