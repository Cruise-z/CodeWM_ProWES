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
  /// @brief Checks if the snake has collided with itself or the map boundaries
  /// @param snake Reference to the snake entity
  /// @param map Reference to the game map
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake Reference to the snake entity
  /// @param food Reference to the food entity
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake entity
  /// @param food Reference to the food entity
  /// @param map Reference to the game map
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Helper method to check if snake collides with itself
  /// @param snake Reference to the snake entity
  /// @return True if self-collision occurred, false otherwise
  bool CheckSelfCollision(const Snake& snake) const;

  /// @brief Helper method to check if snake collides with map boundaries
  /// @param snake Reference to the snake entity
  /// @param map Reference to the game map
  /// @return True if boundary collision occurred, false otherwise
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_