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
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * management. It acts as the decision maker for the game flow.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with a reference to the game map.
     * This allows the rules to check boundaries and other map-related constraints.
     * 
     * @param map The game map that defines the playable area
     */
    explicit Rules(const Map& map);

    /**
     * @brief Checks if the snake has collided with anything.
     * 
     * Determines if the snake's head has collided with the map boundaries
     * or with any part of the snake's own body.
     * 
     * @param snake The snake to check for collisions
     * @return bool True if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head is currently at the same position
     * as the food item.
     * 
     * @param snake The snake to check
     * @param food The food item to check against
     * @return bool True if the snake has consumed the food, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the game state transitions, such as:
     * - Growing the snake when food is consumed
     * - Ending the game when a collision occurs
     * 
     * @param snake The snake whose state might change
     * @param food The food item that might be consumed
     * @param game_over Reference to a boolean indicating if the game is over
     * @return bool True if the game state was updated, false otherwise
     */
    bool updateGameState(Snake& snake, Food& food, bool& game_over) const;

    /**
     * @brief Gets a reference to the game map.
     * 
     * @return const Map& Reference to the game map
     */
    const Map& getMap() const;

 private:
    /// @brief Reference to the game map that defines boundaries
    const Map& map_;
};

#endif  // INCLUDE_RULES_H_