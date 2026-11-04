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

/// @brief Game rules and state transition logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with itself or the map boundaries
  /// @param snake Snake entity to check
  /// @param map Game map boundaries
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake Snake entity
  /// @param food Food entity
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Snake entity to potentially grow
  /// @param food Food entity to possibly consume
  /// @param map Game map for boundary checks
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake* snake, Food* food, const Map& map) const;

 private:
  /// @brief Maximum number of moves before game over (for demo purposes)
  static constexpr uint32_t kMaxMoves = 1000;
  
  /// @brief Counter for total moves made in the game
  mutable uint32_t move_count_;
};

#endif  // INCLUDE_RULES_H_