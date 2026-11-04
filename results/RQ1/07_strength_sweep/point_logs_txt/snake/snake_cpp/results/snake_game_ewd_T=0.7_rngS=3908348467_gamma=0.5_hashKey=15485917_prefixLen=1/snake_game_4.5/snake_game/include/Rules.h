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

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * This class contains all the business logic for determining game outcomes,
 * checking collisions, and managing game state changes based on player actions
 * and game events.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * This method determines if the snake's head position is invalid, which could
     * be due to collision with its own body or hitting the map edges.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head position matches the food position,
     * indicating food consumption.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake when
     * food is consumed, and potentially ending the game if a collision occurs.
     * 
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map (may be needed for boundary checks)
     * @return true if the game should continue, false if it should end
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map) const;

 private:
    /// @brief Default threshold for determining game over condition (not used directly in current implementation)
    static constexpr int kDefaultThreshold = 0;
};

#endif  // INCLUDE_RULES_H_