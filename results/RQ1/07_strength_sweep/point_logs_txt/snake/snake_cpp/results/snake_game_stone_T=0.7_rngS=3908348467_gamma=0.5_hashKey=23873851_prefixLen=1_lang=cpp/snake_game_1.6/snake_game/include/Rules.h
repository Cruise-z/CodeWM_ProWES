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

/// @brief Represents the outcome of a game state update
enum class GameOutcome {
  kContinue,  ///< Game should continue
  kGameOver   ///< Game is over
};

/// @brief Implements game rules and state transitions
class Rules {
 public:
  /// @brief Constructs a new Rules instance with default settings
  Rules();

  /// @brief Checks if the snake has collided with itself
  /// @param snake The snake to check
  /// @return True if collision detected, false otherwise
  bool CheckSelfCollision(const Snake& snake) const;

  /// @brief Checks if the snake has eaten the food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Checks if the snake has hit the map boundary
  /// @param snake The snake to check
  /// @param map The map to check against
  /// @return True if collision with boundary detected, false otherwise
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake in the game
  /// @param food The food in the game
  /// @param map The game map
  /// @return Game outcome indicating whether game should continue or end
  GameOutcome UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_