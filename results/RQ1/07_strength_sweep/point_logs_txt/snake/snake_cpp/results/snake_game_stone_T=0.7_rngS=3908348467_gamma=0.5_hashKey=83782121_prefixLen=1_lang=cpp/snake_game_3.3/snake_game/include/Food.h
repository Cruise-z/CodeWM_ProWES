#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game
 * 
 * This class manages the food's position and generation mechanics.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at position (0, 0)
     */
    Food();

    /**
     * @brief Destroy the Food object
     */
    ~Food();

    /**
     * @brief Generate food at the specified position
     * 
     * @param x X coordinate for food placement
     * @param y Y coordinate for food placement
     */
    void generate(int x, int y);

    /**
     * @brief Consume the food (typically called when snake eats it)
     */
    void consume();

    /**
     * @brief Get the current x position of the food
     * 
     * @return int The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the food
     * 
     * @return int The y coordinate
     */
    int getY() const;

    /**
     * @brief Check if food is currently active/visible
     * 
     * @return true if food exists
     * @return false if food has been consumed
     */
    bool isActive() const;

private:
    // Food position
    int x_;
    int y_;
    
    // Whether food is currently active
    bool active_;
};

#endif // FOOD_H