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
 * @brief Enumerates possible game states.
 */
enum class GameState {
    RUNNING,
    GAME_OVER,
    WIN
};

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class manages the core game logic including collision detection,
 * food consumption checks, and game state updates. It ensures that the game
 * follows the defined rules and transitions between states appropriately.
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
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines if the snake's head has collided with the map boundaries
     * or with any of its own body segments.
     * 
     * @param snake The snake object to check for collisions.
     * @param map The game map to check against.
     * @return bool True if a collision occurred, false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head is at the same position as the food.
     * 
     * @param snake The snake object to check.
     * @param food The food object to check against.
     * @return bool True if food was consumed, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Evaluates the current game situation and updates the state accordingly.
     * For example, if the snake collides, the game ends. If the snake grows
     * to a certain size, the player might win.
     * 
     * @param snake The current snake state.
     * @param food The current food state.
     * @param map The current map state.
     * @return GameState The updated game state.
     */
    GameState update_game_state(const Snake& snake, const Food& food, const Map& map) const;

 private:
    /** @brief The target length the snake must reach to win the game. */
    static constexpr size_t kWinLength = 10;
};

#endif  // INCLUDE_RULES_H_