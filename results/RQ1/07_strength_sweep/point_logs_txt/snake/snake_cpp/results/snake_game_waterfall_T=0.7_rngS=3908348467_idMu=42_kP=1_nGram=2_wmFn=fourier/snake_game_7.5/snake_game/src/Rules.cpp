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
  if (!IsPositionInBounds(head, map)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from index 1 to avoid comparing head with itself
  std::vector<Position> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is currently a placeholder for potential future game state updates
  // For now, it does nothing as the actual logic is handled in Game::Run()
  // This method could be extended to handle scoring, level progression, etc.
}

bool Rules::IsPositionInBounds(const Position& position, const Map& map) const {
  return (position.x >= 0 && 
          position.x < static_cast<int>(map.GetWidth()) &&
          position.y >= 0 && 
          position.y < static_cast<int>(map.GetHeight()));
}