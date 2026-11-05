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
#include <vector>
#include <utility>

/**
 * @brief Contains game rules and state transition logic.
 * 
 * This class encapsulates all the business logic for the game rules,
 * including collision detection, food consumption checks, and game state
 * management. It operates on the game entities and determines the next
 * state of the game based on the current conditions.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default parameters.
     */
    Rules();

    /**
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines whether the snake has collided with the map boundaries
     * or with any part of its own body.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map defining the boundaries.
     * @return bool True if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake The snake entity to check.
     * @param food The food item to check against.
     * @return bool True if food was consumed, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method applies the game rules to update the state of the game
     * after each iteration. It handles snake growth when food is consumed
     * and sets the game over flag if a collision occurs.
     * 
     * @param snake Reference to the snake entity to update.
     * @param food Reference to the food item to update.
     * @param map The game map for boundary checking.
     * @param is_game_over Reference to the game over flag to update.
     * @return bool True if the game state was updated successfully, false otherwise.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& is_game_over) const;

private:
    // Flag to indicate if the game is over
    mutable bool is_game_over_;
};

#endif  // INCLUDE_RULES_H_