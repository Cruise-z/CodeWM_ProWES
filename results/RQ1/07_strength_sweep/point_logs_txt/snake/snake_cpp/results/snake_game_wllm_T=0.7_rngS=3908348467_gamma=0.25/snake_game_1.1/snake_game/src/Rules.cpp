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

Rules::Rules() {
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the head position of the snake
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We need to check if the head position matches any body segment
  std::vector<Position> segments = snake.GetSegments();
  
  // Skip the head when checking for self-collision
  for (size_t i = 1; i < segments.size(); ++i) {
    if (head == segments[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // In a more complex game, this might trigger game over logic
    // For now, we'll just return as the game loop handles termination
    return;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate();
  }
}