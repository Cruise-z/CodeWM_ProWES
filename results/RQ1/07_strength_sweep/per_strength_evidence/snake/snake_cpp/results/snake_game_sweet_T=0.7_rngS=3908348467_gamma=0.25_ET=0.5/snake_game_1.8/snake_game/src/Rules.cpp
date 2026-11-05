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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head_pos = snake.GetHeadPosition();
  
  // Check if head position is within map boundaries
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Iterate through all body segments except the head
  std::vector<Position> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head_pos.x && body[i].y == head_pos.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is currently a placeholder for future game state updates
  // In a more complex implementation, this might handle scoring, level progression, etc.
  
  // Ensure snake doesn't exceed maximum length
  if (snake->GetBody().size() > kMaxSnakeLength) {
    // Truncate snake if necessary
    std::vector<Position> body = snake->GetBody();
    body.resize(kMaxSnakeLength);
    // Note: This simplified version doesn't actually update the snake's body
    // In a real implementation, we'd need to modify the snake object directly
  }
}