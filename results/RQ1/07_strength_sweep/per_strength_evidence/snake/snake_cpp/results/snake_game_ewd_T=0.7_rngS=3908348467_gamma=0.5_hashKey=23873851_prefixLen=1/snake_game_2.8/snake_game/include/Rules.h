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

class Rules {
 public:
  // Constructor initializes rules with default settings
  Rules();
  
  // Check if snake collides with itself or boundaries
  bool check_collision(const Snake& snake, const Map& map) const;
  
  // Check if snake has consumed food
  bool check_food_consumption(const Snake& snake, const Food& food) const;
  
  // Update game state based on current conditions
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  // Whether the game is currently running
  bool is_running_;
};

}  // namespace snake_game

#endif  // INCLUDE_RULES_H_