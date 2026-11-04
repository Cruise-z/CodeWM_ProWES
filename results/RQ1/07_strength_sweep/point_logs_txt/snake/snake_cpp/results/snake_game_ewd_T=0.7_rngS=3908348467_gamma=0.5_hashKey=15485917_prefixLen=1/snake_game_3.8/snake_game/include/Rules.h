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
 * @brief Implements game rules and state transitions
 * 
 * This class contains all the business logic for the Snake game rules,
 * including collision detection, food consumption checks, and game state
 * updates. It operates purely on the domain entities without any UI or
 * environment dependencies.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with boundaries or itself
     * 
     * @param snake The snake to check for collision
     * @param map The game map with boundaries
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food
     * 
     * @param snake The snake whose head position is checked
     * @param food The food item to check against
     * @return true if snake head is at food position, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions
     * 
     * This method handles game state transitions such as:
     * - Snake growth after consuming food
     * - Game over conditions (collision)
     * 
     * @param snake Reference to the snake to potentially grow
     * @param food Reference to the food to possibly consume
     * @param map Reference to the map for boundary checks
     * @return true if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
    /**
     * @brief Helper method to check if a point is within map boundaries
     * 
     * @param point Point to check
     * @param map The game map
     * @return true if point is within map boundaries, false otherwise
     */
    bool isWithinBoundaries(const Point& point, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_