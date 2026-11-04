/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /**
     * Default constructor for Food class.
     * Initializes the food with a default position and map reference.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.map = new Map();
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not collide with the snake's body.
     */
    public void generate() {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position collides with any snake segment
            validPosition = !map.isCollisionWithSnake(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }
}