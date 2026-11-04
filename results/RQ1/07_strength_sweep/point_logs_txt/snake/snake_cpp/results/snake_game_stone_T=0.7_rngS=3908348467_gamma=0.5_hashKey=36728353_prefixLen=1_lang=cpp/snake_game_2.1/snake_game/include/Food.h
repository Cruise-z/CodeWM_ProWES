#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food item in the game
 * 
 * Manages the food's position and provides functionality for generating and consuming food
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food with a default position
     */
    Food();

    /**
     * @brief Generate new food at a random position
     * 
     * Places the food at a random location within the game map boundaries
     */
    void generate();

    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed and prepares for generating new food
     */
    void consume();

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
     * @brief Check if food is currently consumed
     * 
     * @return true if food has been consumed
     * @return false if food is active
     */
    bool isConsumed() const;

private:
    /** @brief Current position of the food */
    std::pair<int, int> position_;

    /** @brief Flag indicating if food has been consumed */
    bool consumed_;
};

#endif // FOOD_H