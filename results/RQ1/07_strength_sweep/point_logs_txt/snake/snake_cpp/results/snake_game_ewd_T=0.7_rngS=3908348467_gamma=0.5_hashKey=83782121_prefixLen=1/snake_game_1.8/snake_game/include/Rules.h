/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

/**
 * @brief Manages game rules and state transitions for the Snake game.
 * 
 * The Rules class encapsulates all game logic related to collision detection,
 * food consumption, and game state management. It acts as a mediator between
 * the game components to enforce game rules and determine game outcomes.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance with default settings.
     * 
     * Initializes the rules manager with default parameters for game logic.
     */
    Rules();

    /**
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Evaluates whether the snake's head has collided with the map boundaries
     * or with any of its own body segments.
     * 
     * @param snake The snake entity to check for collisions
     * @param map The game map that defines boundaries
     * @return bool True if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position,
     * indicating that the snake has eaten the food item.
     * 
     * @param snake The snake entity to check
     * @param food The food item to check against
     * @return bool True if the snake has consumed the food, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game rules to transition the game state. This includes handling
     * food consumption, snake growth, and determining if the game should continue.
     * 
     * @param snake The snake entity whose state may change
     * @param food The food item that may be consumed
     * @param map The game map used for boundary checks
     * @return bool True if the game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    /// @brief Flag indicating whether the game is currently running
    bool game_running_;
};

#endif  // INCLUDE_RULES_H_