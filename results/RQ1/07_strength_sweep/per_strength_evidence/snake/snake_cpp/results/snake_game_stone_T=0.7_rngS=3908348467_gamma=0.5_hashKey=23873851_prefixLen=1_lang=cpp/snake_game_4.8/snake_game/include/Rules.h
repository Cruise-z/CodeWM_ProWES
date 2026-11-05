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
  // Check if snake collides with map boundaries or itself
  bool CheckCollision(const Snake& snake, const Map& map) const;
  
  // Check if food is consumed when snake head is at food position
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
  
  // Update game state based on current conditions
  void UpdateGameState(bool& game_over, const Snake& snake, const Map& map, const Food& food) const;

 private:
  // Helper method to check if two positions are equal
  bool PositionsEqual(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const;
};

#endif  // INCLUDE_RULES_H_