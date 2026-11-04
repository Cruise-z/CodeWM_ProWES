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
#include <vector>

/// @brief Game rules engine class that handles state transitions and game logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with itself or the boundaries
  /// @param snake_head The current head position of the snake
  /// @param obstacles A vector of positions representing obstacles (e.g., snake body)
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Position& snake_head, 
                      const std::vector<Position>& obstacles) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_head The current head position of the snake
  /// @param food_position The current position of the food
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head,
                            const Position& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake entity
  /// @param food The food entity
  /// @param map The game map
  /// @return True if the game should continue, false if game over
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum allowed length for the snake
  static constexpr int kMaxSnakeLength = 100;
};

#endif  // INCLUDE_RULES_H_