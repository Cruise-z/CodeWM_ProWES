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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if snake collides with walls or itself
  /// @param snake Snake entity to check
  /// @param map Game map to check against
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Check if snake has consumed food
  /// @param snake Snake entity to check
  /// @param food Food entity to check
  /// @return True if snake head is at food position, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake Snake entity to update
  /// @param food Food entity to update
  /// @param map Game map to check against
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating if game is over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_