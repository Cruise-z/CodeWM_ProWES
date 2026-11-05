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
#include "Map.h"
#include "Food.h"

/**
 * @brief Governs the game rules and state transitions.
 * 
 * The Rules class implements the core game logic including collision detection,
 * food consumption checks, and game state management. It ensures that the game
 * follows the defined rules and transitions properly between states.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with walls or itself.
     * 
     * This method determines whether the snake's head position is outside
     * the map boundaries or intersects with any of its own body segments.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if a collision occurred, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * This method determines whether the snake's head is at the same position
     * as the food item, indicating food consumption.
     * 
     * @param snake The snake to check
     * @param food The food item to check against
     * @return true if food was consumed, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as:
     * - Growing the snake when food is consumed
     * - Updating food position after consumption
     * - Detecting game over conditions
     * 
     * @param snake The snake whose state needs updating
     * @param food The food item whose state needs updating
     * @param map The game map (used for boundary checks)
     * @return true if the game should continue, false if game over
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
    /**
     * @brief Helper method to check if snake head collides with body segments.
     * 
     * @param snake The snake to check
     * @return true if head collides with body, false otherwise
     */
    bool CheckSelfCollision(const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_