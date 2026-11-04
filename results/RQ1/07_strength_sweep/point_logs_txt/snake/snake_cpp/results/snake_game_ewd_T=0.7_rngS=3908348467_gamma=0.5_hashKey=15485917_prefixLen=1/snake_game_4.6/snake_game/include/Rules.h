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
 * @brief Game rules engine that manages state transitions and collision detection.
 * 
 * This class encapsulates all the business logic for determining game state
 * changes, detecting collisions, and handling interactions between game entities.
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
     * @param snake The snake to check for boundary collision
     * @param map The game map to check against
     * @return true if collision with map boundaries occurred, false otherwise
     */
    bool check_boundary_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake The snake to check for self-collision
     * @return true if collision with self occurred, false otherwise
     */
    bool check_self_collision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if snake head is at the same position as food, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method determines whether the game should continue or end
     * based on collision detection and other game rules.
     * 
     * @param snake The snake in the game
     * @param food The food in the game
     * @param map The game map
     * @return true if game should continue, false if game over
     */
    bool update_game_state(const Snake& snake, const Food& food, const Map& map);

 private:
    bool game_over_;  ///< Flag indicating if the game is over
};

#endif  // INCLUDE_RULES_H_