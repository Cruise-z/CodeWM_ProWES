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
 * This class implements the core game rules including collision detection,
 * food consumption checks, and game state management. It provides methods
 * to evaluate the current game state and determine if the game should continue.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * This method evaluates whether the snake's head position intersects
     * with any of its body segments or goes outside the map boundaries.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map defining valid boundaries.
     * @return bool True if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * This method determines whether the snake's head position matches
     * the food's position, indicating consumption.
     * 
     * @param snake The snake entity to check.
     * @param food The food item to check against.
     * @return bool True if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method applies the game rules to update the state of the game
     * components. It handles snake growth when food is consumed and manages
     * the food generation after consumption.
     * 
     * @param snake The snake entity to update.
     * @param food The food item to update.
     * @param map The game map for boundary checks.
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     * @return bool True if the game state was updated successfully, false if game over.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, 
                        int map_width, int map_height);

private:
    // Flag to indicate if the game is over
    bool is_game_over_;
};

#endif  // INCLUDE_RULES_H_