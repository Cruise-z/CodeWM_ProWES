#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the food's position and provides functionality
 * for generating and consuming food items.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random position.
     * 
     * Places the food at a new location within the game boundaries.
     * 
     * @param max_x The maximum x-coordinate for food placement
     * @param max_y The maximum y-coordinate for food placement
     */
    void generate(int max_x, int max_y);

    /**
     * @brief Consumes the food item.
     * 
     * Marks the food as consumed, typically used when the snake eats it.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The coordinates of the food's position
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param position The new position for the food
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Checks if the food is currently consumed.
     * 
     * @return True if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

private:
    // The food's position stored as coordinates
    std::pair<int, int> position_;
    
    // Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif // FOOD_H