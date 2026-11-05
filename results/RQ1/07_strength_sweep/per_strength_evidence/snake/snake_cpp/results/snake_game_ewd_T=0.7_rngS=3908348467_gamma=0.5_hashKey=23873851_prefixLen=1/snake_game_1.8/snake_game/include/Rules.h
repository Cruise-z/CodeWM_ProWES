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
 * @brief Implements game rules and state transitions
 * 
 * This class handles the core game logic including collision detection,
 * food consumption checking, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or boundaries
     * 
     * Determines if the snake's head position collides with any part of its body
     * or goes outside the map boundaries.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check boundaries against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake to check for food consumption
     * @param food The food to check against
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This method applies game rules to update the state after each move.
     * It handles snake growth when food is consumed and detects game over conditions.
     * 
     * @param snake The snake whose state needs updating
     * @param food The food whose state needs updating
     * @param map The game map used for boundary checking
     * @return true if game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Flag to indicate if the game is over
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_