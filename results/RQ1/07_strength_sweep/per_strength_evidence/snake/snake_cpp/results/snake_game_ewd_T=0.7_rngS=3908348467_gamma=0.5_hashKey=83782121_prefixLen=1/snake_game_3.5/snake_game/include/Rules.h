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
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundary.
     * 
     * @param snake Reference to the snake entity to check.
     * @param map Reference to the game map to check against.
     * @return True if the snake's head is outside the map boundaries; false otherwise.
     */
    bool check_boundary_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake Reference to the snake entity to check.
     * @return True if the snake's head has intersected with any of its body segments; false otherwise.
     */
    bool check_self_collision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return True if the snake's head position matches the food position; false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method evaluates all game rules and determines if the game should continue
     * or end. It also handles actions like growing the snake when food is consumed.
     * 
     * @param snake Reference to the snake entity to potentially grow.
     * @param food Reference to the food entity to possibly consume.
     * @param map Reference to the game map for boundary checks.
     * @return True if the game should continue; false if the game is over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int GAME_OVER = -1;  ///< Constant representing game over state
    static constexpr int GAME_RUNNING = 1;///< Constant representing running game state
};

#endif // RULES_H