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
 * @brief Defines game rules and state transitions for the Snake game
 * 
 * This class encapsulates all the business logic related to game rules,
 * including collision detection, food consumption, and game state management.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default parameters.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return bool True if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return bool True if the snake's head position matches the food position, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles game state transitions such as growing the snake
     * when food is consumed, and potentially ending the game if a collision occurs.
     * 
     * @param snake The snake whose state needs to be updated
     * @param food The food whose state needs to be updated
     * @param map The game map
     * @param food_consumed Flag indicating whether food was consumed in the current frame
     * @param collision_occurred Flag indicating whether a collision occurred in the current frame
     */
    void updateGameState(Snake& snake, Food& food, const Map& map, 
                        bool food_consumed, bool collision_occurred) const;

 private:
    /// @brief Flag indicating if the game is currently running
    bool is_running_;
};

#endif  // INCLUDE_RULES_H_