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

#include <vector>
#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Enumerates the possible game states.
 */
enum class GameState : std::int8_t {
    RUNNING = 0,
    GAME_OVER = 1
};

/**
 * @brief Implements the game rules and state transitions.
 * 
 * This class contains all the business logic for the game rules,
 * including collision detection, food consumption checks, and
 * game state management.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules object.
   * 
   * Initializes the rules with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * @param snake The snake in the game.
   * @param food The food in the game.
   * @param map The game map.
   * @param current_state The current game state.
   * @return The updated game state.
   */
  GameState update_game_state(const Snake& snake, 
                              const Food& food, 
                              const Map& map, 
                              GameState current_state) const;

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_