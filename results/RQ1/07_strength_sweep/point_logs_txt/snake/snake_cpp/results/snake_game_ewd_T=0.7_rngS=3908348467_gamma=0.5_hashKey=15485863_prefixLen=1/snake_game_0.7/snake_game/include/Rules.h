#ifndef RULES_H
#define RULES_H

#include <utility>
#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state management.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * @param snake The snake entity to check.
     * @param map The game map.
     * @return bool True if the snake has collided with boundaries, false otherwise.
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake The snake entity to check.
     * @return bool True if the snake has collided with itself, false otherwise.
     */
    bool checkSelfCollision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @return bool True if the snake's head position matches the food position, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This function handles game state transitions such as:
     * - Snake growth when food is consumed
     * - Game over conditions
     * 
     * @param snake The snake entity to update.
     * @param food The food entity to update.
     * @param map The game map.
     * @param game_over Reference to a boolean flag indicating if the game is over.
     * @return bool True if the game state was updated successfully, false otherwise.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    static const int DIRECTION_UP;    ///< Direction constant for up movement
    static const int DIRECTION_RIGHT; ///< Direction constant for right movement
    static const int DIRECTION_DOWN;  ///< Direction constant for down movement
    static const int DIRECTION_LEFT;  ///< Direction constant for left movement
};

#endif // RULES_H