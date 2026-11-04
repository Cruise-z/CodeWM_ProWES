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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsInBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  const auto& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (PositionsEqual(head, body[i])) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is alive
  if (!food.IsAlive()) {
    return false;
  }
  
  // Get snake head position and food position
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if they are at the same position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(bool& game_over, const Snake& snake, const Map& map, const Food& food) const {
  // Check for collision
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Game continues, no need to set game_over to true
    return;
  }
  
  // No special condition met, game continues
  game_over = false;
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return pos1.first == pos2.first && pos1.second == pos2.second;
}