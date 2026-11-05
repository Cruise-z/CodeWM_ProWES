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

/**
 * @brief Provides game rules and state transition logic for the Snake game
 * 
 * This class contains all the business logic for determining game state
 * transitions, collision detection, and food consumption events.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with walls or itself
     * 
     * Determines if the snake's head position is outside the map boundaries
     * or if it has collided with its own body.
     * 
     * @param snake The snake object to check for collisions
     * @param map The game map defining boundaries
     * @return true if collision occurred, false otherwise
     */
    static bool checkCollision(const Snake& snake, const Map& map);

    /**
     * @brief Checks if the snake has consumed food
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return true if food was consumed, false otherwise
     */
    static bool checkFoodConsumption(const Snake& snake, const Food& food);

    /**
     * @brief Updates the game state based on current conditions
     * 
     * This method orchestrates the state transitions in the game by:
     * - Checking for collisions
     * - Checking for food consumption
     * - Handling snake growth when food is consumed
     * - Handling food regeneration when consumed
     * 
     * @param snake The snake object to update
     * @param food The food object to update
     * @param map The game map for boundary checks
     * @return true if game should continue, false if game over
     */
    static bool updateGameState(Snake& snake, Food& food, const Map& map);

 private:
    /**
     * @brief Checks if a position is within map boundaries
     * 
     * @param position The position to check
     * @param map The map to check against
     * @return true if position is within bounds, false otherwise
     */
    static bool isPositionWithinBounds(const Position& position, const Map& map);

    /**
     * @brief Checks if snake collides with its own body
     * 
     * @param snake The snake to check
     * @return true if collision with self occurs, false otherwise
     */
    static bool checkSelfCollision(const Snake& snake);
};

#endif  // INCLUDE_RULES_H_