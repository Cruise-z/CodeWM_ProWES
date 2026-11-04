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
 * @brief Game rules and state transition manager.
 * 
 * This class encapsulates all the game logic rules including collision detection,
 * food consumption checks, and game state updates. It provides pure rule-based
 * functionality that is independent of UI or runtime environment.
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
     * @brief Checks if a position collides with game boundaries or snake body.
     * 
     * Determines whether a given position is invalid due to collision with
     * map boundaries or the snake's own body.
     * 
     * @param position The position to check for collision.
     * @param map The game map to check against.
     * @return true if collision occurs, false otherwise.
     */
    bool check_collision(const Position& position, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food at its current position.
     * 
     * Determines whether the snake's head position matches the food position,
     * indicating food consumption.
     * 
     * @param snake_head The current head position of the snake.
     * @param food The food object to check against.
     * @return true if food is consumed, false otherwise.
     */
    bool check_food_consumption(const Position& snake_head, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game rules to update the state, such as growing the snake
     * when food is consumed or ending the game when collisions occur.
     * 
     * @param snake The snake whose state needs updating.
     * @param food The food object to potentially consume.
     * @param map The game map for boundary checks.
     * @return true if game should continue, false if game over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map) const;

 private:
    // No private members needed for current implementation
};

#endif  // INCLUDE_RULES_H_