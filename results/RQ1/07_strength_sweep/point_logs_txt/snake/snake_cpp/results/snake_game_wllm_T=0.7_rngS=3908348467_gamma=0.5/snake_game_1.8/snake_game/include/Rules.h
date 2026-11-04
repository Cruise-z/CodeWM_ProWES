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
 * This class encapsulates all game rules and state transitions,
 * including collision detection, food consumption checks, and
 * game state management.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision detected, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food consumed, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * after consuming food and checking for game over conditions.
     * 
     * @param snake Reference to the snake object to update
     * @param food Reference to the food object to update
     * @param map Reference to the game map
     * @return true if game should continue, false if game over
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Game state flags
    bool is_game_over_;
};

#endif  // INCLUDE_RULES_H_