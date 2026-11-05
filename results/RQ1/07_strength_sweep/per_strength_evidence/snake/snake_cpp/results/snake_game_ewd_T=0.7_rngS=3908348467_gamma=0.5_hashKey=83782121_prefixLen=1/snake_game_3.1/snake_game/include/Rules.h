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
 * collision detection, and food consumption events. It acts as the decision maker
 * for the game's progression and determines when the game should end.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings for game logic.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * Evaluates whether the snake's head position is outside the map boundaries
     * or intersects with any of its own body segments.
     * 
     * @param snake Reference to the snake entity to check
     * @param map Reference to the game map to check boundaries
     * @return True if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake Reference to the snake entity to check
     * @param food Reference to the food entity to check
     * @return True if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the rules to determine what happens next in the game, such as
     * whether the snake should grow after consuming food, or if the game should end.
     * 
     * @param snake Reference to the snake entity to update
     * @param food Reference to the food entity to update
     * @param map Reference to the game map for boundary checks
     * @return True if the game should continue, false if the game is over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    static const int GAME_OVER = -1;  ///< Constant representing game over state
    static const int GAME_RUNNING = 1;///< Constant representing running game state
};

#endif // RULES_H