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

/// @brief Game rules and state management
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Check if the snake has collided with itself or the boundaries
  /// @param snake The snake to check
  /// @param map The game map to check against
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Check if the snake has consumed the food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update the game state based on current conditions
  /// @param snake The snake whose state needs updating
  /// @param food The food whose state needs updating
  /// @param map The game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum number of moves allowed before game over
  static constexpr uint32_t kMaxMoves = 1000;
  
  /// @brief Counter for the number of moves made in the game
  uint32_t move_count_;
};

#endif  // INCLUDE_RULES_H_