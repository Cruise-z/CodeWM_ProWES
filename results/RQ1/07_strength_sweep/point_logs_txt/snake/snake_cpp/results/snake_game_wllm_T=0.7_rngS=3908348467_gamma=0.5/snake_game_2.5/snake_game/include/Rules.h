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

  /// @brief Checks if a position collides with map boundaries or snake body
  /// @param position Position to check for collision
  /// @param map Game map boundaries
  /// @param snake Current snake state
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Position& position, const Map& map, const Snake& snake) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake_head_position Head position of the snake
  /// @param food Current food position
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head_position, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake to potentially grow
  /// @param food Reference to the food to potentially consume
  /// @param map Game map boundaries
  void UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Default map boundaries for collision checks
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
};

#endif  // INCLUDE_RULES_H_