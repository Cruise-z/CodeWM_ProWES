#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, consumption, and positioning of food items
 * that the snake can eat to grow longer.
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
     * @brief Generates a new food item at a random valid position.
     * 
     * Places the food at a location that does not overlap with the snake's body.
     * 
     * @param map Reference to the game map to ensure valid placement.
     * @param snake Reference to the snake to avoid placing food on top of it.
     */
    void generate(const Map& map, const Snake& snake);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed, typically called when the snake eats it.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food.
     */
    std::vector<int> get_position() const;

    /**
     * @brief Checks if the food is currently available (not consumed).
     * 
     * @return True if the food is available, false otherwise.
     */
    bool is_available() const;

private:
    std::vector<int> position_;     ///< Current position of the food item
    bool available_;                ///< Flag indicating if the food is currently available
    static const int DEFAULT_X = 5; ///< Default x-coordinate for food position
    static const int DEFAULT_Y = 5; ///< Default y-coordinate for food position
};

#endif // FOOD_H