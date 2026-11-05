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
  // Check for self-collision
  if (CheckSelfCollision(snake)) {
    return true;
  }
  
  // Check for boundary collision
  if (CheckBoundaryCollision(snake, map)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head_position = snake_position[0];
  auto food_position = food.GetPosition();
  
  // Check if head position matches food position
  return (head_position.first == food_position.first && 
          head_position.second == food_position.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // In a real implementation, this might handle score updates,
  // level progression, etc. For now, we just return true to continue
  // the game loop.
  return true;
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& segments = snake.GetPosition();
  if (segments.empty()) {
    return false;
  }
  
  auto head = segments[0];
  
  // Check if head collides with any other segment
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i].first == head.first && segments[i].second == head.second) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  const auto& segments = snake.GetPosition();
  if (segments.empty()) {
    return false;
  }
  
  auto head = segments[0];
  
  // Check if head position is outside map boundaries
  return !map.IsWithinBounds(head.first, head.second);
}