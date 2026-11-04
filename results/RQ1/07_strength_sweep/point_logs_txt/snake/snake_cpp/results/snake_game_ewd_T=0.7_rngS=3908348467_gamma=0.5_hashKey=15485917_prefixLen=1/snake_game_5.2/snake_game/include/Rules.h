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

#include <utility>
#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * This class contains all the business logic for determining game outcomes,
 * checking collisions, and managing game state changes based on player actions
 * and game events.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake object to check for collisions
     * @param map The game map to check boundaries against
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return true if the snake's head position matches the food position, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on the current conditions.
     * 
     * This method determines whether the game should continue or end based on
     * collision detection and food consumption checks.
     * 
     * @param snake The snake object
     * @param food The food object
     * @param map The game map
     * @param game_over Reference to a boolean indicating if the game is over
     * @param score Reference to an integer representing the current score
     * @return true if the game should continue, false if it should end
     */
    bool update_game_state(const Snake& snake, 
                          const Food& food, 
                          const Map& map, 
                          bool& game_over, 
                          int& score) const;

 private:
    /// @brief Default score value
    static constexpr int kDefaultScore = 0;
};

#endif  // INCLUDE_RULES_H_