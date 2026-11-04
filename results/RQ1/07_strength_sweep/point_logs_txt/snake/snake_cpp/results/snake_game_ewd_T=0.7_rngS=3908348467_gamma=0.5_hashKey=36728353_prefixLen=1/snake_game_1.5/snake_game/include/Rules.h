#ifndef RULES_H
#define RULES_H

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Enforces game rules and manages state transitions.
 * 
 * The Rules class implements the core game logic, including collision detection,
 * food consumption checks, and game state updates. It ensures the game follows
 * defined rules and maintains proper state throughout gameplay.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or the map boundaries.
     * 
     * Evaluates whether the snake's head position is invalid due to self-collision
     * or going out of map bounds.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map defining valid boundaries.
     * @return true if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     * 
     * Determines whether the snake's head is at the same position as the food.
     * 
     * @param snake The snake entity to check against food.
     * @param food The food entity to check against snake.
     * @return true if food was consumed, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * Applies game rules to transition from the current state to the next state.
     * This includes handling food consumption, updating snake length, and checking
     * for game over conditions.
     * 
     * @param snake The snake entity whose state needs updating.
     * @param food The food entity whose state needs updating.
     * @param map The game map for boundary checks.
     * @return true if the game should continue, false if game over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    static const int GAME_OVER_SCORE = -1;  ///< Score indicating game over condition
};

#endif // RULES_H