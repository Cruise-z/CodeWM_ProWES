#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents food in the game
 * 
 * Food is generated at random positions on the game map and can be consumed by the snake.
 */
class Food {
private:
    /// Position of the food on the game map
    std::pair<int, int> position_;

public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at a default position.
     */
    Food();
    
    /**
     * @brief Destroy the Food object
     */
    ~Food() = default;
    
    /**
     * @brief Generate food at a specified position
     * 
     * @param position The position where food should be generated
     */
    void generate(const std::pair<int, int>& position);
    
    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed. In a real implementation, this might involve
     * generating new food or resetting the position.
     */
    void consume();
    
    /**
     * @brief Get the current position of the food
     * 
     * @return The position of the food as a pair of integers (x, y)
     */
    std::pair<int, int> getPosition() const;
    
    /**
     * @brief Check if food is currently available
     * 
     * @return true if food exists, false otherwise
     */
    bool isAvailable() const;
};

#endif // FOOD_H