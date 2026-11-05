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
 * @brief Game rules and state transition management class.
 *
 * Implements the core game rules including collision detection,
 * food consumption checking, and game state updates.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules instance.
     *
     * @param map The game map used for boundary and collision checks
     */
    explicit Rules(const Map& map);

    /**
     * @brief Checks if the snake has collided with boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @param map The game map used for boundary checks
     * @return True if collision detected, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     *
     * @param snake The snake whose head position is checked
     * @param food The food whose position is checked
     * @return True if snake head overlaps with food position, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     *
     * This method should be called after each game cycle to update
     * game state such as snake growth when food is consumed.
     *
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map used for checks
     */
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
    const Map& map_;  ///< Reference to the game map for boundary checks
};

#endif  // INCLUDE_RULES_H_