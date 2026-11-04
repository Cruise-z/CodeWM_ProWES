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
 * such as collision detection, food consumption, and game state updates.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake entity to check for collisions
     * @param map The game map to check against boundaries
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake The snake entity to check
     * @param food The food item to check against
     * @return true if the snake's head position matches the food position, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on the current conditions.
     * 
     * This method handles game state transitions such as growing the snake
     * when food is consumed and generating new food.
     * 
     * @param snake The snake entity to update
     * @param food The food item to update
     * @param map The game map used for food generation
     */
    void update_game_state(Snake& snake, Food& food, const Map& map) const;

 private:
    static constexpr int kDefaultScoreIncrement = 1;  ///< Default points awarded per food consumed
};

#endif  // INCLUDE_RULES_H_