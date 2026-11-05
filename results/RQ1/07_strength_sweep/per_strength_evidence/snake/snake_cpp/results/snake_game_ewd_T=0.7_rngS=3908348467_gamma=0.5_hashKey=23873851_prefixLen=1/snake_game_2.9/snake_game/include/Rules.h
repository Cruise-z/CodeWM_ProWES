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

class Rules {
 public:
  // Constructor initializes rules with game components
  Rules(const Snake& snake, const Food& food, const Map& map);

  // Check if the snake has collided with itself or boundaries
  bool check_collision() const;

  // Check if the snake has consumed food
  bool check_food_consumption() const;

  // Update game state based on current conditions
  void update_game_state();

 private:
  // Reference to the snake in the game
  const Snake& snake_;

  // Reference to the food in the game
  const Food& food_;

  // Reference to the map in the game
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_