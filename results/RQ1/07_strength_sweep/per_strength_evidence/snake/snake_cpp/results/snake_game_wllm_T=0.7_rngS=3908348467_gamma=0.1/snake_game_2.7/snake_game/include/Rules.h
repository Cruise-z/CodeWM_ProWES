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

/// @brief Game rules engine that handles state transitions and collision detection
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();
  
  /// @brief Checks if the snake has collided with the boundaries or itself
  /// @param snake The snake to check for collisions
  /// @param map The game map to check against boundaries
  /// @return True if collision occurred, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;
  
  /// @brief Checks if the snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check against
  /// @return True if food was consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;
  
  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake to update
  /// @param food Reference to the food to update
  /// @param map Reference to the map to update
  /// @return True if game should continue, false if game over
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum number of moves before game over (optional feature)
  static constexpr int kMaxMoves = 1000;
  
  /// @brief Counter for tracking game moves
  int move_count_;
};

#endif  // INCLUDE_RULES_H_