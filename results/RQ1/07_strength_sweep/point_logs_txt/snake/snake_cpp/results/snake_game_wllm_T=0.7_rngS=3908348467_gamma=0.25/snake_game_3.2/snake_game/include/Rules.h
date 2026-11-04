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

/// @brief Game rules and state transition logic class
class Rules {
 public:
  /// @brief Check if the snake has collided with the boundaries or itself
  /// @param head_position The current head position of the snake
  /// @param map The game map to check against
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(Position head_position, const Map& map) const;
  
  /// @brief Check if the snake has consumed food
  /// @param snake The snake object
  /// @param food The food object
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
  
  /// @brief Update the game state based on current conditions
  /// @param snake The snake object to update
  /// @param food The food object to update
  /// @param map The game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Helper function to check if a position collides with snake body
  /// @param head_position The head position to check
  /// @param snake The snake object
  /// @return True if collision with body occurs, false otherwise
  bool CheckBodyCollision(Position head_position, const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_