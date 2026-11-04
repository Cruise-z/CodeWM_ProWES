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
 * @brief Encapsulates the game rules and state transition logic.
 * 
 * This class handles all the core game rules including collision detection,
 * food consumption checks, and game state updates. It serves as the rule engine
 * that governs how the game progresses and responds to player actions.
 */
class Rules {
public:
    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * This method determines whether the snake's current position violates
     * the game's boundary rules or causes self-collision.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * This method determines whether the snake's head position matches
     * the current food position, indicating food consumption.
     * 
     * @param snake The snake to check for food consumption.
     * @param food The food item to check against.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * when food is consumed or ending the game when a collision occurs.
     * 
     * @param snake The snake whose state needs updating.
     * @param food The food whose state needs updating.
     * @param is_game_over Reference to a boolean indicating game over state.
     * @return true if the game state was updated successfully, false otherwise.
     */
    bool UpdateGameState(Snake& snake, Food& food, bool& is_game_over) const;

private:
    // No private members required for this implementation
};

#endif  // INCLUDE_RULES_H_