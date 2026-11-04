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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake head position
  auto head_position = snake.GetHeadPosition();
  
  // Check if head is within map bounds
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Get all snake positions
  auto snake_positions = snake.GetPositions();
  
  // Remove the head from the positions since we're checking if head collides
  // with any other segment
  snake_positions.erase(snake_positions.begin());
  
  // Check if head position matches any other segment
  return std::find(snake_positions.begin(), snake_positions.end(), 
                   head_position) != snake_positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake head position
  auto head_position = snake.GetHeadPosition();
  
  // Get food position
  auto food_position = food.GetPosition();
  
  // Check if they match
  return head_position == food_position;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // If game is already not running, return false
  if (!is_running_) {
    return false;
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map.GetWidth(), map.GetHeight());
  }
  
  // Game continues
  return true;
}