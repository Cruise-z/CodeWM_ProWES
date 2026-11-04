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
 * @brief Implements the core game rules and state transitions.
 * 
 * This class contains all the business logic for determining game outcomes,
 * checking collisions, and managing game state based on the rules of the
 * Snake game.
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
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the transition of game state, such as
     * increasing score, growing the snake, or ending the game.
     * 
     * @param snake Reference to the snake object to update
     * @param food Reference to the food object to update
     * @param map Reference to the map object (for boundary checks)
     * @return true if game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
    // Game state tracking
    uint32_t score_;
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_