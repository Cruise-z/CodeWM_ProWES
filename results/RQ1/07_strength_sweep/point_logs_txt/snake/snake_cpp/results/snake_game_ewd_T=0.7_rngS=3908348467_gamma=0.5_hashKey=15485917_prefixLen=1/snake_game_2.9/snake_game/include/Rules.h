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
 * @brief Implements game rules and state transitions for the Snake game
 * 
 * This class contains all the business logic for determining game states,
 * checking collisions, and handling food consumption events.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * @param map The game map to enforce boundaries on
     */
    explicit Rules(const Map& map);

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake to check for collisions
     * @return bool True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return bool True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method determines whether the game should continue or end
     * based on collision detection and food consumption.
     * 
     * @param snake The snake in the game
     * @param food The food item in the game
     * @param game_over Reference to a boolean indicating if the game is over
     * @return bool True if the game state was updated, false otherwise
     */
    bool updateGameState(const Snake& snake, const Food& food, bool& game_over) const;

 private:
    /// @brief The game map that defines boundaries
    const Map& map_;
};

#endif  // INCLUDE_RULES_H_