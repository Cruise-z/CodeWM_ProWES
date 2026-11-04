#ifndef RULES_H
#define RULES_H

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, food consumption, and game over conditions.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * @param snake Reference to the snake entity.
     * @param map Reference to the game map.
     * @return True if the snake's head is out of bounds, false otherwise.
     */
    bool check_boundary_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake Reference to the snake entity.
     * @return True if the snake has collided with itself, false otherwise.
     */
    bool check_self_collision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return True if the snake's head position matches the food position, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the logic for:
     * - Growing the snake when food is consumed
     * - Checking for game over conditions
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     * @return True if the game should continue, false if the game is over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    bool game_over_;  ///< Flag indicating if the game is over
};

#endif // RULES_H