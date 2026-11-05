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

/// @brief Game rules engine that manages game state transitions and collision detection
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with itself or the map boundaries
  /// @param snake The snake entity to check
  /// @param map The game map boundaries
  /// @return True if collision occurred, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake The snake entity
  /// @param food The food entity
  /// @return True if food was consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake entity to update
  /// @param food The food entity to update
  /// @param map The game map
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum number of moves before game over due to no progress
  static constexpr uint16_t kMaxMovesWithoutProgress = 100;
  
  /// @brief Counter for moves without significant progress
  uint16_t moves_without_progress_;
};

#endif  // INCLUDE_RULES_H_