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
  /// @brief Check if the snake has collided with the boundaries or itself
  /// @param snake Snake entity to check
  /// @param map Game map for boundary checking
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;
  
  /// @brief Check if the snake has consumed food
  /// @param snake Snake entity
  /// @param food Food entity
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
  
  /// @brief Update game state based on current conditions
  /// @param snake Snake entity to update
  /// @param food Food entity to update
  /// @param map Game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Helper function to check if snake head collides with its own body
  /// @param snake Snake entity
  /// @return True if collision with self occurred, false otherwise
  bool CheckSelfCollision(const Snake& snake) const;
  
  /// @brief Helper function to check if snake head is out of map boundaries
  /// @param snake Snake entity
  /// @param map Game map
  /// @return True if collision with boundaries occurred, false otherwise
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_