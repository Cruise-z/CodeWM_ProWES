#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules object.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * @param snake Reference to the snake entity.
     * @param map Reference to the game map.
     * @return True if collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return True if food was consumed, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    static constexpr uint16_t default_map_width_ = 20;   ///< Default map width
    static constexpr uint16_t default_map_height_ = 20;  ///< Default map height
};

#endif // RULES_H