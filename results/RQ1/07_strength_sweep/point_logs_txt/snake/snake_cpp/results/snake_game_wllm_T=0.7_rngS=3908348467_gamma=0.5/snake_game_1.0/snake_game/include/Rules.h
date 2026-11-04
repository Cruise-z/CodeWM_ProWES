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
#include <cstdint>

/**
 * @brief Game rules engine class.
 * 
 * This class encapsulates all the game rules and state transition logic,
 * including collision detection, food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Checks if the snake has collided with the boundaries or itself.
     * 
     * @param snake Reference to the snake to check for collisions
     * @param map Reference to the game map to check boundary collisions
     * @return True if a collision occurred, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake Reference to the snake
     * @param food Reference to the food
     * @return True if the snake's head position matches the food position, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake when food is consumed
     * and checking for game over conditions.
     * 
     * @param snake Reference to the snake to update
     * @param food Reference to the food to update
     * @param map Reference to the game map
     * @return True if the game should continue, false if game over
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    /// @brief Default constructor (private to prevent instantiation)
    Rules() = default;
    
    /// @brief Copy constructor (private to prevent copying)
    Rules(const Rules&) = delete;
    
    /// @brief Assignment operator (private to prevent assignment)
    Rules& operator=(const Rules&) = delete;
};

#endif  // INCLUDE_RULES_H_