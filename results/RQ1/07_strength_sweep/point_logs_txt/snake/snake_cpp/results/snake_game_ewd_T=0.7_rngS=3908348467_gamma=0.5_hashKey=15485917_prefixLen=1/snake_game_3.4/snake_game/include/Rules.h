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
 * This class encapsulates all the business logic related to game rules,
 * including collision detection, food consumption checks, and game state
 * management. It operates purely on the domain entities without any
 * UI or I/O dependencies.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with walls or itself
     * 
     * Determines whether the snake's head position is outside the map
     * boundaries or intersects with any part of its own body.
     * 
     * @param snake The snake object to check for collisions
     * @param map The game map defining boundaries
     * @return true if collision occurred, false otherwise
     */
    static bool checkCollision(const Snake& snake, const Map& map);

    /**
     * @brief Checks if the snake has consumed food
     * 
     * Determines whether the snake's head position matches the food's
     * current position, indicating food consumption.
     * 
     * @param snake The snake object
     * @param food The food object
     * @return true if food was consumed, false otherwise
     */
    static bool checkFoodConsumption(const Snake& snake, const Food& food);

    /**
     * @brief Updates the game state based on current conditions
     * 
     * Applies game rules to update the state of the snake (growth) and
     * food (generation) based on whether food was consumed.
     * 
     * @param snake The snake object to potentially grow
     * @param food The food object to potentially regenerate
     * @param map The game map for food generation constraints
     * @param food_consumed Flag indicating if food was consumed
     */
    static void updateGameState(Snake& snake, Food& food, const Map& map, bool food_consumed);
};

#endif  // INCLUDE_RULES_H_