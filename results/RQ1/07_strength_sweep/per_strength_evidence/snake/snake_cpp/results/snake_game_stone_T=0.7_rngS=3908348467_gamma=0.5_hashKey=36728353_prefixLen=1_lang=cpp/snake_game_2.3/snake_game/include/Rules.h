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
 * @brief Represents the outcome of a game state update.
 */
enum class GameState {
    RUNNING,
    GAME_OVER
};

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class encapsulates all the business logic for the snake game,
 * including collision detection, food consumption handling, and game state
 * management. It operates on the current state of the snake, food, and map
 * to determine the next game state.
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
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * collision with its own body or the map edges.
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return true if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake to check
   * @param food The food to check against
   * @return true if food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies all game rules to transition from the current
   * game state to the next state. It checks for collisions, food consumption,
   * and updates the snake and food accordingly.
   * 
   * @param snake The snake in the current game state
   * @param food The food in the current game state
   * @param map The game map in the current game state
   * @return The updated game state
   */
  GameState update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_