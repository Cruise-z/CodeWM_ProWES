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
#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game outcomes, checking collisions, and managing game state transitions.
 * It evaluates whether the game should continue or end based on the
 * current positions of the snake, food, and map boundaries.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * Evaluates whether the snake's head position is invalid due to
     * self-collision or going out of bounds.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game rules to update the state of the snake and food
     * based on whether food was consumed and if collisions occurred.
     * 
     * @param snake The snake whose state needs updating
     * @param food The food whose state needs updating
     * @param map The game map for boundary checking
     * @return true if the game should continue, false if it should end
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map) const;

private:
    /// Flag indicating whether the game is currently running
    bool is_running_;
};

#endif  // INCLUDE_RULES_H_