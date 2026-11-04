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

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption checks, and game state
 * management. It operates on the core game entities to enforce the rules
 * of the game.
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
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * This method determines whether the snake's head position is outside
     * the map boundaries or intersects with any part of its own body.
     * 
     * @param snake Reference to the snake object to check
     * @param map Reference to the game map
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method performs necessary state transitions such as growing
     * the snake when food is consumed, or ending the game if a collision occurs.
     * 
     * @param snake Reference to the snake object to update
     * @param food Reference to the food object to update
     * @param map Reference to the game map
     * @param game_over Reference to a boolean flag indicating if game is over
     * @return true if game state was updated successfully, false otherwise
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
    static constexpr int kDefaultScoreIncrement = 10;  ///< Default points awarded for food consumption
};

#endif  // INCLUDE_RULES_H_