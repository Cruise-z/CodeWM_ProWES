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
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption handling, and game state
 * management. It acts as a pure rule engine that doesn't depend on
 * UI or input handling.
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
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines if the snake's head has collided with the map boundaries
     * or with any of its own body segments.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check boundaries against.
     * @return bool True if a collision occurred, false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake entity to check.
     * @param food The food entity to check against.
     * @return bool True if the snake has consumed the food, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the consequences of food consumption (snake growth) and
     * collision detection (game over). This method should be called
     * after each game tick to advance the game state.
     * 
     * @param snake The snake entity whose state may change.
     * @param food The food entity whose state may change.
     * @param map The game map (used for boundary checks).
     * @return bool True if the game should continue, false if game over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Flag to indicate if the game is currently running
    bool is_game_running_;
    
    // Default game state flag
    static constexpr bool kDefaultGameRunning = true;
};

#endif  // INCLUDE_RULES_H_