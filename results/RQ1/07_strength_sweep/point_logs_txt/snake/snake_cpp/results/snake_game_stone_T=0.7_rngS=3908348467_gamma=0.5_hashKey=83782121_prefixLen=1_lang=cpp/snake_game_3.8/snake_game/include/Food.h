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
     * @brief Generate food at specified position
     * 
     * @param x X coordinate for food placement
     * @param y Y coordinate for food placement
     */
    void generate(int x, int y);

    /**
     * @brief Consume the food
     * 
     * This method marks the food as consumed and resets its position.
     */
    void consume();

    /**
     * @brief Get the current x position of the food
     * 
     * @return int Current x position
     */
    int getX() const;

    /**
     * @brief Get the current y position of the food
     * 
     * @return int Current y position
     */
    int getY() const;

    /**
     * @brief Check if food is currently active (not consumed)
     * 
     * @return true if food is active
     * @return false if food has been consumed
     */
    bool isActive() const;

private:
    // Food position
    int x_;
    int y_;
    
    // Food state
    bool active_;
};

#endif // FOOD_H