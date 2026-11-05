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
 * @brief Implements game rules and state transitions for the Snake game
 * 
 * This class contains all the business logic for determining game state
 * transitions, including collision detection, food consumption, and game
 * over conditions.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with the map boundaries
     * 
     * @param snake The snake to check for collisions
     * @param map The map to check against
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food
     * 
     * @param snake The snake to check
     * @param food The food to check
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions
     * 
     * This method determines if the game should continue or end based on
     * collision and food consumption states.
     * 
     * @param snake The snake in the game
     * @param food The food in the game
     * @param map The map in the game
     * @return true if the game should continue, false if game over
     */
    bool updateGameState(const Snake& snake, const Food& food, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_