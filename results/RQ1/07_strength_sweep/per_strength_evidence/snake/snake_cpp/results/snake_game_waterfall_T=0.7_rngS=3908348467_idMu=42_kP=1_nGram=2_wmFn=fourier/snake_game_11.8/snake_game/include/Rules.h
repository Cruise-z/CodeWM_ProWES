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
 * @brief Contains game rules and state transition logic.
 *
 * This class encapsulates the core game rules such as collision detection,
 * food consumption checking, and game state updates.
 */
class Rules {
 public:
    /**
     * @brief Check if the snake has collided with itself or the map boundaries.
     *
     * @param snake The snake object to check for collisions
     * @param map The map object representing game boundaries
     * @return true if collision occurred, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     *
     * @param snake The snake object to check against food
     * @param food The food object to check against snake
     * @return true if food was consumed, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     *
     * @param snake The snake object whose state might change
     * @param food The food object whose state might change
     * @param map The map object whose state might change
     */
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
    static constexpr int kDefaultWidth = 10;   ///< Default map width
    static constexpr int kDefaultHeight = 10;  ///< Default map height
};

#endif  // INCLUDE_RULES_H_