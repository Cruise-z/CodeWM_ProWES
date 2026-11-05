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
 * @brief Enum class representing the possible game states.
 */
enum class GameState {
  RUNNING,
  GAME_OVER,
  WIN
};

/**
 * @brief Rules class managing game rules and state transitions.
 * 
 * This class implements the core game logic including collision detection,
 * food consumption checks, and game state management. It determines when
 * the game should end and what the next state should be.
 */
class Rules {
 public:
  /**
   * @brief Construct a new Rules object.
   * 
   * Initializes the rules with default settings.
   */
  Rules();

  /**
   * @brief Destroy the Rules object.
   * 
   * Default destructor.
   */
  ~Rules() = default;

  /**
   * @brief Check for collisions between snake and boundaries or itself.
   * 
   * Determines if the snake has collided with the map boundaries or with
   * its own body segments.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Check if the snake has consumed the food.
   * 
   * Determines if the snake's head is currently at the same position as the food.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Update the game state based on current conditions.
   * 
   * Evaluates the current game state and returns the next state. This method
   * should be called after each game tick to determine if the game should
   * continue or end.
   * 
   * @param snake The current snake state.
   * @param food The current food state.
   * @param map The current map state.
   * @return GameState The updated game state.
   */
  GameState UpdateGameState(const Snake& snake, const Food& food, const Map& map) const;

 private:
  // Game rules configuration
  static constexpr int kWinScore = 10;  // Score needed to win (optional feature)
};

#endif  // INCLUDE_RULES_H_