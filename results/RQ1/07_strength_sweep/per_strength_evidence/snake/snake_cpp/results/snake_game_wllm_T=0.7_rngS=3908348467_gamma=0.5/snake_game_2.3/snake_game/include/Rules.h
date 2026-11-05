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
#include <vector>

/// @brief Game rules and state transition engine
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if a position collides with map boundaries or snake body
  /// @param position Position to check for collision
  /// @param map Game map boundaries
  /// @param snake Current snake state
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Position& position, const Map& map, const Snake& snake) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake_head_position Head position of the snake
  /// @param food Current food position
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head_position, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake to update
  /// @param food Reference to the food to update
  /// @param map Game map boundaries
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Minimum allowed snake length
  static constexpr int kMinSnakeLength = 1;

  /// @brief Maximum allowed snake length (arbitrary large value for now)
  static constexpr int kMaxSnakeLength = 1000;
};

#endif  // INCLUDE_RULES_H_