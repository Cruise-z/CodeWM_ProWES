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
  // Check if snake head collides with itself
  if (IsSelfCollision(snake)) {
    return true;
  }
  
  // Check if snake head is out of map bounds
  if (IsBoundaryCollision(snake, map)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  Position head_position = snake.GetHeadPosition();
  Position food_position = food.GetPosition();
  
  return (head_position.x == food_position.x && 
          head_position.y == food_position.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is meant to be called after each game tick to update state
  // In a real implementation, this might handle more complex state transitions
  // For now, it's mainly a placeholder for potential future extensions
  
  // Example of possible future implementation:
  // - Handle special power-ups
  // - Manage score updates
  // - Implement level progression
  // Currently does nothing beyond what's already handled in Game::Run()
}

bool Rules::IsSelfCollision(const Snake& snake) const {
  Position head = snake.GetHeadPosition();
  
  // Start from index 1 to avoid comparing head with itself
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetSegment(i);  // This method needs to be added to Snake class
    if (head.x == segment.x && head.y == segment.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::IsBoundaryCollision(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsWithinBounds(head);
}