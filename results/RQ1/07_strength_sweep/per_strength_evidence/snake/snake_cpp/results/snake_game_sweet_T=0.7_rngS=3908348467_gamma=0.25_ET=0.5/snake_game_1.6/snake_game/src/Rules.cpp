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
#include <algorithm>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Position& head_position) const {
  Position head = head_position;
  if (head_position.x == 0 && head_position.y == 0) {
    // If no explicit head position provided, use snake's current head
    head = snake.GetHeadPosition();
  }
  
  // Check boundary collision
  Map map;
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check self-collision (skip the head segment)
  std::vector<Position> body = snake.GetBody();
  if (body.size() < 2) {
    return false;
  }
  
  // Start from index 1 to skip head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsPresent()) {
    return false;
  }
  
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is currently a placeholder for future game state updates
  // It could handle things like score tracking, level progression, etc.
  
  // For now, we just ensure the snake doesn't exceed max length
  if (snake->GetBody().size() > kMaxSnakeLength) {
    // In a real implementation, we might want to truncate the snake
    // or end the game here
  }
}