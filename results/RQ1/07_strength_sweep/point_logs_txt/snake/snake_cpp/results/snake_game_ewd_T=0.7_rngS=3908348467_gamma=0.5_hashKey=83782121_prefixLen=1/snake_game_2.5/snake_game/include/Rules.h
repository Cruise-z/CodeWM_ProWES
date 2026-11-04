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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game states, checking collisions, and handling interactions between
 * game entities. It acts as the rule engine for the Snake game.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rule engine with references to the game entities
     * it needs to enforce rules against.
     * 
     * @param snake Reference to the game's snake entity.
     * @param food Reference to the game's food entity.
     * @param map Reference to the game's map entity.
     */
    Rules(const Snake& snake, const Food& food, const Map& map);

    /**
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines if the snake has collided with the map boundaries or with
     * any part of its own body.
     * 
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision() const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head is currently occupying the same position
     * as the food on the map.
     * 
     * @return true if food has been consumed, false otherwise.
     */
    bool check_food_consumption() const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the rules to update the game state. This includes:
     * - Handling food consumption (growing the snake)
     * - Detecting game over conditions (collisions)
     * 
     * @return true if the game should continue, false if game over.
     */
    bool update_game_state();

private:
    const Snake& snake_;  ///< Reference to the game's snake entity.
    const Food& food_;    ///< Reference to the game's food entity.
    const Map& map_;      ///< Reference to the game's map entity.
};

#endif  // INCLUDE_RULES_H_