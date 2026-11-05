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
#include <stdexcept>

/**
 * @brief Game rules and state transition manager.
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption checks, and game state management. It provides methods
 * to validate game actions and determine when the game should end.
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
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * Determines whether the snake's head position is outside the map boundaries
     * or collides with any of its own body segments.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines whether the snake's head position matches the food's position.
     * 
     * @param snake The snake to check.
     * @param food The food to check against.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the game state transitions such as growing the snake
     * when food is consumed, or ending the game when a collision occurs.
     * 
     * @param snake The snake whose state needs to be updated.
     * @param food The food whose state needs to be updated.
     * @param map The game map for boundary checks.
     * @return true if the game should continue, false if the game has ended.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Flag to indicate if the game is currently running
    bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_