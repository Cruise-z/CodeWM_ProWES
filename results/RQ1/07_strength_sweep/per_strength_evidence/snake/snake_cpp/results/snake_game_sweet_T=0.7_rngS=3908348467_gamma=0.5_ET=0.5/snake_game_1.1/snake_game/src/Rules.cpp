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

Rules::Rules()
    : is_running_(true) {
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first segment)
  auto head_position = snake.GetPosition().front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  auto segments = snake.GetPosition();
  // Remove head from segments to avoid self-collision check
  segments.erase(segments.begin());
  
  // Check if head position matches any body segment
  return std::find(segments.begin(), segments.end(), head_position) != segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Get food position
  auto food_position = food.GetPosition();
  
  // Check if head position matches food position
  return head_position == food_position;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
  
  // Move the snake
  // Note: In a full implementation, this would be called with a direction
  // For now, we'll just move in the current direction
  // This is a placeholder - in practice, direction would come from input
  // For the scope of this exercise, we assume the snake moves automatically
  // or direction is handled externally
  
  return is_running_;
}