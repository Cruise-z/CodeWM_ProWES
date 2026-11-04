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

/// @brief Game rules engine that handles game state transitions and collision detection
class Rules {
 public:
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if the snake has collided with itself or the map boundaries
  /// @param snake Snake to check for collisions
  /// @param map Game map to check against
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Check if the snake has consumed the food
  /// @param snake Snake to check
  /// @param food Food to check
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update the game state based on current conditions
  /// @param snake Snake whose state may change
  /// @param food Food whose state may change
  /// @param map Game map
  void UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating if the game is over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_