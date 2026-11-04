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
#include <vector>

/**
 * @brief Encapsulates the game rules and state transitions.
 * 
 * This class implements the core game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check.
     * @param food The food to check against.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * after consuming food and updating game over conditions.
     * 
     * @param snake The snake whose state needs to be updated.
     * @param food The food whose state needs to be updated.
     * @param map The game map (used for boundary checks).
     * @param game_over Reference to the game over flag to be updated.
     */
    void UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    /**
     * @brief Checks if the snake's head collides with any part of its body.
     * 
     * @param snake The snake to check.
     * @return true if collision with self occurs, false otherwise.
     */
    bool CheckSelfCollision(const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_