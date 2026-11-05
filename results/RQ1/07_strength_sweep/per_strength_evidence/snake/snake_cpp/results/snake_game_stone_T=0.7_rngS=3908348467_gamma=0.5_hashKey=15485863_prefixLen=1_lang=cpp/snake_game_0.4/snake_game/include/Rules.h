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
 * @brief Game rules and state transition manager.
 * 
 * This class encapsulates all the game rules and state transitions,
 * including collision detection, food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules manager with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * This method determines if the snake's head is either out of bounds
     * or colliding with its own body.
     * 
     * @param snake Reference to the snake to check for collisions.
     * @param map Reference to the game map to check boundaries.
     * @return true if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * This method determines if the snake's head is currently at the same
     * position as the food.
     * 
     * @param snake Reference to the snake to check against food position.
     * @param food Reference to the food to check against snake position.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the game state transitions such as growing the snake
     * when food is consumed and updating game over conditions.
     * 
     * @param snake Reference to the snake to potentially grow.
     * @param food Reference to the food to potentially consume.
     * @param map Reference to the game map for boundary checks.
     * @return true if the game should continue, false if game over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag indicating if the game is currently running
    bool is_running_;
    
    /// Score of the game
    uint32_t score_;
};

#endif  // INCLUDE_RULES_H_