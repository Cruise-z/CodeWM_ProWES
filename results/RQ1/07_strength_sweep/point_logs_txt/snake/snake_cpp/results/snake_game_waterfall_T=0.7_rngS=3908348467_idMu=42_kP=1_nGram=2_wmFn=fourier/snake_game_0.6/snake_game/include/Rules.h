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

/// @brief Game rules and state transition logic
class Rules {
 public:
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if snake collides with itself or boundaries
  /// @param snake The snake to check
  /// @param map The game map
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Check if snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake The snake entity
  /// @param food The food entity
  /// @param map The game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Default map dimensions used for collision checks
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
};

#endif  // INCLUDE_RULES_H_