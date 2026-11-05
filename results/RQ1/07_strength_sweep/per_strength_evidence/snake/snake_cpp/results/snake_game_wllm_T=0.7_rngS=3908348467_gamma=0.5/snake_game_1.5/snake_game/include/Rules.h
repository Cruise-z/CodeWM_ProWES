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
#include "Snake.h"
#include "Map.h"

/**
 * @brief Encapsulates game rules and state transitions.
 * 
 * This class implements the core game logic including collision detection,
 * food consumption checks, and game state management.
 */
class Rules {
public:
    /**
     * @brief Check if the snake has collided with boundaries or itself.
     * 
     * Determines whether the snake's current position violates game boundaries
     * or causes a self-collision.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return true If a collision is detected.
     * @return false If no collision is detected.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food.
     * 
     * Determines whether the snake's head is currently positioned at the same
     * location as the food.
     * 
     * @param snake The snake to check.
     * @param food The food to check against.
     * @return true If the snake has consumed the food.
     * @return false If the snake has not consumed the food.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method applies game rules to update the state, such as growing
     * the snake when food is consumed or ending the game if a collision occurs.
     * 
     * @param snake The snake whose state needs updating.
     * @param food The food whose state needs updating.
     * @param map The game map.
     * @param game_over Reference to a boolean indicating game over state.
     * @return true If the game state was updated successfully.
     * @return false If an error occurred during state update.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    // Helper method to check for self-collision
    bool CheckSelfCollision(const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_