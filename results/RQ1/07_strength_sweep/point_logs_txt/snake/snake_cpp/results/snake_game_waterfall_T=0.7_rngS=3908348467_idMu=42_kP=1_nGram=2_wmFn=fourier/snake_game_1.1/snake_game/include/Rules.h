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

class Rules {
 public:
  // Constructor initializes rules with default settings
  Rules();

  // Check if snake collides with boundaries or itself
  bool CheckCollision(const Snake& snake, const Map& map) const;

  // Check if snake has consumed the food
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  // Update game state based on current conditions
  void UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // Threshold for determining if food has been consumed
  static constexpr int kConsumptionThreshold = 1;
};

#endif  // INCLUDE_RULES_H_