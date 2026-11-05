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
#include <cstdint>

/**
 * @brief Game rules and state transition manager.
 * 
 * This class encapsulates all the game rules and state transition logic,
 * including collision detection, food consumption checks, and game state updates.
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
     * @brief Destroy the Rules object.
     */
    ~Rules() = default;

    /**
     * @brief Check if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if a collision occurred, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if the snake has consumed the food, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * when food is consumed, or ending the game when a collision occurs.
     * 
     * @param snake The snake whose state needs updating
     * @param food The food whose state needs updating
     * @param map The game map (used for boundary checks)
     * @param game_running Reference to the game running flag to update
     * @return true if the game should continue, false if it should end
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_running) const;

private:
    /// @brief Flag indicating if the game is currently running
    bool game_running_;
};

#endif  // INCLUDE_RULES_H_