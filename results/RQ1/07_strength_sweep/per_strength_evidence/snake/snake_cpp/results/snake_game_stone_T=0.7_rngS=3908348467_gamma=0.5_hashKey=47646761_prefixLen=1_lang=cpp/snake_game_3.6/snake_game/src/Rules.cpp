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

Rules::Rules() : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition()[0];
  
  // Check if head collides with boundaries
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  auto body_segments = snake.GetPosition();
  // Skip the first element (head) when checking for collisions
  for (size_t i = 1; i < body_segments.size(); ++i) {
    if (body_segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  auto snake_head = snake.GetPosition()[0];
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collision
  if (CheckCollision(*snake, map)) {
    // In a real implementation, this might trigger a game over state
    // For now, we just increment the score (as a placeholder)
    score_++;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate();
    
    // Increment score
    score_++;
  }
}