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

/// @brief Game rules engine that handles state transitions and game logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with the map boundaries
  /// @param snake The snake to check
  /// @param map The game map
  /// @return True if collision with boundary occurred, false otherwise
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has collided with itself
  /// @param snake The snake to check
  /// @return True if collision with self occurred, false otherwise
  bool CheckSelfCollision(const Snake& snake) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake entity
  /// @param food The food entity
  /// @param map The game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum number of moves before game over due to no food consumption
  static constexpr int kMaxMovesWithoutFood = 500;
  
  /// @brief Counter for moves since last food consumption
  int moves_since_food_;
};

#endif  // INCLUDE_RULES_H_