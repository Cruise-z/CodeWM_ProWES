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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game states, checking collisions, and handling food consumption.
 * It acts as the rule engine for the snake game.
 */
class Rules {
 public:
  /// @brief Type alias for game state
  enum class GameState {
    RUNNING,  ///< Game is actively running
    GAME_OVER ///< Game has ended
  };

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rule engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position intersects with
   * any part of its body or goes outside the map boundaries.
   * 
   * @param snake Reference to the snake entity
   * @param map Reference to the game map
   * @return true if collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food entity
   * @return true if food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method evaluates whether the game should continue running
   * or transition to a game over state.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food entity
   * @param map Reference to the game map
   * @return GameState Updated game state
   */
  GameState update_game_state(const Snake& snake, const Food& food, const Map& map) const;

 private:
  /// @brief Flag indicating if the game is currently running
  GameState game_state_;
};

#endif  // INCLUDE_RULES_H_