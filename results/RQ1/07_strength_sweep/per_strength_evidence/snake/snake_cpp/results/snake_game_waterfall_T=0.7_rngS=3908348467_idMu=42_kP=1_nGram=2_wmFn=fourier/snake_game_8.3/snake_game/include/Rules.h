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

#include <vector>
#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions for the Snake game.
 *
 * This class manages the game's core logic including collision detection,
 * food consumption checking, and overall game state management.
 */
class Rules {
 public:
    /**
     * @brief Construct a new Rules object.
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or the boundaries.
     *
     * @param snake The snake object to check for collisions
     * @param map The map object to check against boundaries
     * @return True if collision detected, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     *
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return True if food consumed, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     *
     * @param snake The snake object to update
     * @param food The food object to update
     * @param map The map object to consider
     * @param score Reference to score variable to update
     * @return True if game should continue, false if game over
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, int& score);

    /**
     * @brief Check if the game is over.
     *
     * @return True if game is over, false otherwise
     */
    bool IsGameOver() const;

 private:
    // Flag indicating if the game is over
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_