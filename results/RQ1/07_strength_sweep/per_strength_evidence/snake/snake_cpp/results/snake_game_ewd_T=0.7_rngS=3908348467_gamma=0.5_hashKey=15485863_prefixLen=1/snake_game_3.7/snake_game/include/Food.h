#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents food in the game
 * 
 * This class manages the food's position and provides functionality
 * for generating and consuming food items.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Get the current position of the food
     * 
     * @return std::pair<int, int> Position of the food
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the food
     * 
     * @param position New position for the food
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Generate new food at a random position
     * 
     * This method places the food at a random location on the game map.
     * The specific implementation of randomness is left to the caller.
     */
    void generate();

    /**
     * @brief Consume the food
     * 
     * This method marks the food as consumed, typically called when
     * the snake moves to the food's position.
     */
    void consume();

    /**
     * @brief Check if the food is currently consumed
     * 
     * @return true if the food has been consumed
     * @return false if the food is still available
     */
    bool isConsumed() const;

private:
    // Current position of the food
    std::pair<int, int> position_;

    // Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif // FOOD_H