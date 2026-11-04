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
#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Represents a game state
enum class GameState {
  RUNNING,
  GAME_OVER
};

/// @brief Game rules and state transition engine
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with the boundaries or itself
  /// @param head_position The head position of the snake
  /// @param body_positions The positions of the snake's body segments
  /// @param map The game map
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Position& head_position,
                      const std::vector<Position>& body_positions,
                      const Map& map) const;

  /// @brief Checks if the snake has consumed food
  /// @param head_position The head position of the snake
  /// @param food_position The position of the food
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Position& head_position,
                            const Position& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param head_position The head position of the snake
  /// @param body_positions The positions of the snake's body segments
  /// @param food_position The position of the food
  /// @param map The game map
  /// @return Updated game state
  GameState UpdateGameState(const Position& head_position,
                            const std::vector<Position>& body_positions,
                            const Position& food_position,
                            const Map& map) const;

 private:
  /// @brief The current game state
  GameState game_state_;
};

#endif  // INCLUDE_RULES_H_