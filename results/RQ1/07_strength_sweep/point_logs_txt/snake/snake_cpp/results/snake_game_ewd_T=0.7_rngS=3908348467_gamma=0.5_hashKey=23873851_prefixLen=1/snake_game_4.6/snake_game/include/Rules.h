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
#include <utility>

namespace snake_game {

/// @brief Implements game rules and state transitions including collision detection
/// and food consumption logic.
class Rules {
 public:
  /// @brief Default constructor for the Rules engine.
  Rules();

  /// @brief Checks if the snake has collided with the map boundaries or itself.
  /// @param snake The snake entity to check for collisions.
  /// @param map The game map that defines boundaries.
  /// @return True if collision detected, false otherwise.
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has consumed the food.
  /// @param snake The snake entity.
  /// @param food The food item.
  /// @return True if snake head collides with food, false otherwise.
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions.
  /// @param snake The snake entity to potentially grow.
  /// @param food The food item to possibly consume.
  /// @param map The game map for boundary checking.
  /// @return True if game should continue, false if game over.
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently running.
  bool is_running_;
};

}  // namespace snake_game

#endif  // INCLUDE_RULES_H_