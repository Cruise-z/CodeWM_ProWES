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

#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPoint(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  // Skip the head itself (index 0) when checking for collisions
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetBody()[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.GetHead() == food.GetPosition();
}

bool Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map, bool& game_over) const {
  // In this simple implementation, we don't modify game state beyond collision handling
  // But we could add features like score tracking, level progression, etc.
  
  // The game_over flag is already set by CheckCollision(), so we just return true to indicate
  // that the game state has been processed
  return true;
}