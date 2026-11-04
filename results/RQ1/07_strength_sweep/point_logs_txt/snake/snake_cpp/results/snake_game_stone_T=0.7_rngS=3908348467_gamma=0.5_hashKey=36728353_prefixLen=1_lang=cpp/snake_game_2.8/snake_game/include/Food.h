#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food at random locations and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generate food at a random position within the map boundaries.
     * 
     * @param map Reference to the game map to determine valid positions
     */
    void generate(const Map& map);

    /**
     * @brief Consume the current food.
     * 
     * Marks the food as consumed. The actual removal of food from the game
     * is handled by the game orchestration logic.
     */
    void consume();

    /**
     * @brief Get the current position of the food.
     * 
     * @return Point representing the food position
     */
    Point getPosition() const;

    /**
     * @brief Set the position of the food.
     * 
     * @param position New food position
     */
    void setPosition(const Point& position);

    /**
     * @brief Check if the food is currently consumed.
     * 
     * @return true if food is consumed, false otherwise
     */
    bool isConsumed() const;

private:
    Point position_;    ///< Current position of the food
    bool consumed_;     ///< Flag indicating if food has been consumed
};

#endif // FOOD_H