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
#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Represents a 2D position
using Position = std::pair<int, int>;

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with the boundaries or itself
  /// @param head_position The position of the snake's head
  /// @param body_positions The positions of the snake's body segments
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Position& head_position,
                      const std::vector<Position>& body_positions,
                      int map_width,
                      int map_height) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_head The position of the snake's head
  /// @param food_position The position of the food
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head,
                            const Position& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake object
  /// @param food Reference to the food object
  /// @param map Reference to the map object
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake& snake,
                       Food& food,
                       const Map& map) const;

 private:
  /// @brief Default snake growth size when consuming food
  static constexpr int kDefaultGrowthSize = 1;
};

#endif  // INCLUDE_RULES_H_