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

/**
 * @brief Implements the game rules and state transitions for the Snake game
 * 
 * This class contains all the business logic for determining game state
 * transitions, collision detection, and food consumption.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with the map boundaries or itself
     * @param snake The snake to check for collisions
     * @param map The game map
     * @return true if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    /**
     * @brief Checks if the snake has consumed food
     * @param snake The snake to check
     * @param food The food item to check against
     * @return true if the snake's head position matches the food position, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * @brief Updates the game state based on the current conditions
     * @param snake The snake whose state needs to be updated
     * @param food The food item whose state needs to be updated
     * @param map The game map
     * @return true if the game should continue, false if the game is over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

 private:
    /**
     * @brief Checks if the snake collides with itself
     * @param snake The snake to check
     * @return true if collision with self occurs, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_