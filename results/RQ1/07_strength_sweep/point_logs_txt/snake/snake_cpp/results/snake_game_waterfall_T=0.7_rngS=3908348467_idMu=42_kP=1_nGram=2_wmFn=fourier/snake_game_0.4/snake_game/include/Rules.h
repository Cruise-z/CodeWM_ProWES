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

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if snake collides with itself or map boundaries
  /// @param snake The snake entity to check
  /// @param map The game map boundaries
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if snake has consumed food
  /// @param snake The snake entity
  /// @param food The food item
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake entity
  /// @param food The food item
  /// @param map The game map
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Maximum allowed length of snake before game ends
  static constexpr int kMaxSnakeLength = 100;
};

#endif  // INCLUDE_RULES_H_