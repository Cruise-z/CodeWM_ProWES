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
#include <utility>

/**
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class governs all game mechanics including collision detection,
 * food consumption, and game state management. It evaluates the current game
 * state and determines if the game should continue or end based on defined rules.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings. The rules engine
     * requires references to the snake, food, and map to perform its evaluations.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * Evaluates whether the snake's head position intersects with any part of
     * its own body or goes outside the map boundaries. This determines if the
     * game should end.
     * 
     * @param snake The snake entity to check for collisions
     * @param map The game map that defines boundaries
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head position matches the food's position,
     * indicating that the snake has eaten the food.
     * 
     * @param snake The snake entity to check against food
     * @param food The food item to check against snake
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game rules to transition the game from one state to another.
     * This might include growing the snake when food is consumed, updating
     * scores, or preparing for the next game cycle.
     * 
     * @param snake The snake entity whose state needs updating
     * @param food The food item whose state needs updating
     * @param map The game map used for boundary checks
     * @return true if the game state was successfully updated, false otherwise
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    /// @brief Flag indicating whether the game is currently running
    bool is_game_running_;
};

#endif // INCLUDE_RULES_H_