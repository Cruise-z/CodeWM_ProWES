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

// Represents the result of a game state update
enum class GameState {
  RUNNING,
  GAME_OVER,
  FOOD_CONSUMED
};

class Rules {
 public:
  // Check if the snake has collided with itself or the boundaries
  static bool CheckCollision(const Snake& snake, const Map& map);

  // Check if the snake has consumed the food
  static bool CheckFoodConsumption(const Snake& snake, const Food& food);

  // Update the game state based on current conditions
  static GameState UpdateGameState(const Snake& snake,
                                   const Food& food,
                                   const Map& map);

 private:
  // Private constructor to prevent instantiation
  Rules() = default;
};

}  // namespace snake_game

#endif  // INCLUDE_RULES_H_