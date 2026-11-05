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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state
 * transitions, collision detection, and food consumption. It operates on
 * the game components provided by the Game class.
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
     * Determines if the snake's head position is outside the map boundaries
     * or intersects with any of its own body segments.
     * 
     * @param snake The snake object to check for collisions.
     * @param map The game map to check against.
     * @return bool True if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake object to check.
     * @param food The food object to check against.
     * @return bool True if food was consumed, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the appropriate game rules to update the state, such as
     * making the snake grow when food is consumed.
     * 
     * @param snake The snake object to update.
     * @param food The food object to update.
     * @param map The game map (used for boundary checks).
     * @return bool True if the game should continue, false if game over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

 private:
    // Flag indicating if the game is currently running
    bool is_running_;
};

#endif  // INCLUDE_RULES_H_